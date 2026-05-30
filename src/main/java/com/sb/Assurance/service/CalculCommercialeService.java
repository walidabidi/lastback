package com.sb.Assurance.service;

import com.sb.Assurance.entities.Chevaux;
import com.sb.Assurance.entities.Commerciale;

public interface CalculCommercialeService {
    Chevaux resolveChevaux(int cv);
    double resolveTauxClasse(int classe);
    Commerciale prepareCommerciale(int mf, double prixVoiture, int nbplace, int bgl);
    double calculApayer(int cv, int mf, double prixVoiture, int classe, int nbplace, int bgl, int assistance);
}
