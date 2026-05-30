package com.sb.Assurance.service;

import com.sb.Assurance.entities.Taxi;
import com.sb.Assurance.exception.ResourceNotFoundException;
import com.sb.Assurance.repository.TaxiRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CalculTaxiServiceImpl implements CalculTaxiService {

    private final TaxiRepository taxiRepository;

    @Override
    public Taxi prepareTaxi(int mf, double prixVoiture, int nbplace) {
        double prix = prixVoiture * 1000;
        Taxi as = taxiRepository.findByMF(mf)
            .orElseThrow(() -> new ResourceNotFoundException("Barème Taxi introuvable — MF=" + mf));

        double volRate   = mf == 6 ? 4.78 / 2 : 4.78;
        double incenRate = mf == 6 ? 4.91 / 2 : 4.91;
        as.setVOL(as.getVOL() + prix * volRate);
        as.setINcen(as.getINcen() + prix * incenRate);
        return as;
    }

    @Override
    public double calculApayer(int mf, double prixVoiture, int classe, int nbplace, int bgl, int assistance) {
        Taxi as = prepareTaxi(mf, prixVoiture, nbplace);
        double taux = resolveTauxClasse(classe);

        double rc;
        int bglCalcule;
        if (mf == 6) {
            rc = as.getRc() * taux * 0.50411;
            bglCalcule = (bgl * as.getTBGL()) / 2;
        } else {
            rc = as.getRc() * taux;
            bglCalcule = bgl * as.getTBGL();
        }

        double primeNette = rc + as.getCAS() + as.getVOL() + as.getINcen()
            + bglCalcule + as.getIndAcc() + as.getPTA()
            + (assistance == 1 ? as.getAssitance() : 0);

        double taxe  = (primeNette + as.getCP()) * as.getTaxe();
        double fg    = (as.getCP() + rc) * as.getFG();
        double total = primeNette + taxe + fg + as.getCP() + as.getFSSR();
        return Math.round(total) / 1000.0;
    }

    @Override
    public double resolveTauxClasse(int classe) {
        return taxiRepository.findTauxByClasse(classe);
    }
}
