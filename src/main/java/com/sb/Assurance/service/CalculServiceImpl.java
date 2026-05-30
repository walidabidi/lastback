package com.sb.Assurance.service;

import com.sb.Assurance.entities.Assurance;
import com.sb.Assurance.entities.Chevaux;
import com.sb.Assurance.exception.ResourceNotFoundException;
import com.sb.Assurance.repository.CalculRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CalculServiceImpl implements CalculService {

    private final CalculRepository calculRepository;

    @Override
    public Assurance prepareAssurance(int mf, double prixVoiture, int nbplace, int bgl) {
        double prix = prixVoiture * 1000;
        Assurance as = calculRepository.findByMF(mf)
            .orElseThrow(() -> new ResourceNotFoundException("Barème Assurance introuvable — MF=" + mf));

        double volRate  = mf == 6 ? 2.36 / 2 : 2.36;
        double incenRate = mf == 6 ? 2.75 / 2 : 2.75;
        as.setVOL(as.getVOL() + prix * volRate);
        as.setINcen(as.getINcen() + prix * incenRate);
        as.setPTA(as.getPTA() * (nbplace - 1));
        as.setBGL(as.getBGL() * bgl * as.getTBGL());
        return as;
    }

    @Override
    public double calculApayer(int cv, int mf, double prixVoiture, int classe, int nbplace, int bgl, int assistance) {
        Assurance as = prepareAssurance(mf, prixVoiture, nbplace, bgl);
        Chevaux ch = resolveChevaux(cv);
        double taux = resolveTauxClasse(classe);
        double rc = mf == 6 ? (ch.getRC() * taux) / 2 : ch.getRC() * taux;

        double primeNette = rc + as.getAWA() + as.getVOL() + as.getINcen()
            + as.getBGL() + as.getIndAcc() + as.getPTA()
            + (assistance == 1 ? as.getAssitance() : 0);

        double taxe   = (primeNette + as.getCP()) * as.getTaxe();
        double fg     = (rc + as.getCP()) * as.getFG();
        double total  = primeNette + taxe + fg + as.getCP() + as.getFSSR();
        return Math.round(total) / 1000.0;
    }

    @Override
    public Chevaux resolveChevaux(int cv) {
        int key = switch (cv) {
            case 2             -> 2;
            case 3, 4          -> 3;
            case 5, 6          -> 5;
            case 7, 8, 9, 10   -> 7;
            case 11, 12, 13, 14 -> 11;
            default -> cv >= 15 ? 15 : -1;
        };
        if (key == -1) throw new ResourceNotFoundException("CV non supporté : " + cv);
        return calculRepository.findChevauxByCV(key)
            .orElseThrow(() -> new ResourceNotFoundException("Barème CV introuvable — CV=" + key));
    }

    @Override
    public double resolveTauxClasse(int classe) {
        return calculRepository.findTauxByClasse(classe);
    }
}
