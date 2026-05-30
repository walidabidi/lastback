package com.sb.Assurance.service;

import com.sb.Assurance.entities.Chevaux;
import com.sb.Assurance.entities.Commerciale;
import com.sb.Assurance.exception.ResourceNotFoundException;
import com.sb.Assurance.repository.CalculComRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CalculCommercialeServiceImpl implements CalculCommercialeService {

    private final CalculComRepository calculComRepository;

    @Override
    public Commerciale prepareCommerciale(int mf, double prixVoiture, int nbplace, int bgl) {
        double prix = prixVoiture * 1000;
        Commerciale as = calculComRepository.findByMF(mf)
            .orElseThrow(() -> new ResourceNotFoundException("Barème Commerciale introuvable — MF=" + mf));

        double volRate   = mf == 6 ? 2.36 / 2 : 2.36;
        double incenRate = mf == 6 ? 3.93 / 2 : 3.93;
        as.setVOL(as.getVOL() + prix * volRate);
        as.setINcen(as.getINcen() + prix * incenRate);
        as.setPTA(as.getPTA() * (nbplace - 1));
        as.setBGL(as.getBGL() * bgl * as.getTBGL());
        return as;
    }

    @Override
    public double calculApayer(int cv, int mf, double prixVoiture, int classe, int nbplace, int bgl, int assistance) {
        Commerciale as = prepareCommerciale(mf, prixVoiture, nbplace, bgl);
        Chevaux ch = resolveChevaux(cv);
        double taux = resolveTauxClasse(classe);
        double rc1 = mf == 6 ? (ch.getRC1() * taux) / 2 : ch.getRC1() * taux;

        double primeNette = rc1 + as.getCAS() + as.getVOL() + as.getINcen()
            + as.getBGL() + as.getIndAcc() + as.getPTA()
            + (assistance == 1 ? as.getAssitance() : 0);

        double taxe  = (primeNette + as.getCP()) * as.getTaxe();
        double fg    = (rc1 + as.getCP()) * as.getFG();
        double total = primeNette + taxe + fg + as.getCP() + as.getFSSR();
        return Math.round(total) / 1000.0;
    }

    @Override
    public Chevaux resolveChevaux(int cv) {
        int key = switch (cv) {
            case 2              -> 2;
            case 3, 4           -> 3;
            case 5, 6           -> 5;
            case 7, 8, 9, 10    -> 7;
            case 11, 12, 13, 14 -> 11;
            default -> cv >= 15 ? 15 : -1;
        };
        if (key == -1) throw new ResourceNotFoundException("CV non supporté : " + cv);
        return calculComRepository.findChevauxByCV(key)
            .orElseThrow(() -> new ResourceNotFoundException("Barème CV introuvable — CV=" + key));
    }

    @Override
    public double resolveTauxClasse(int classe) {
        return calculComRepository.findTauxByClasse(classe);
    }
}
