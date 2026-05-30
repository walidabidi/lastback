package com.sb.Assurance.service;

import com.sb.Assurance.entities.Assurance;
import com.sb.Assurance.entities.Chevaux;

public interface CalculService {
    Chevaux resolveChevaux(int cv);
    double resolveTauxClasse(int classe);
    Assurance prepareAssurance(int mf, double prixVoiture, int nbplace, int bgl);
    double calculApayer(int cv, int mf, double prixVoiture, int classe, int nbplace, int bgl, int assistance);
}
