package com.sb.Assurance.service;

import com.sb.Assurance.entities.Taxi;

public interface CalculTaxiService {
    double resolveTauxClasse(int classe);
    Taxi prepareTaxi(int mf, double prixVoiture, int nbplace);
    double calculApayer(int mf, double prixVoiture, int classe, int nbplace, int bgl, int assistance);
}
