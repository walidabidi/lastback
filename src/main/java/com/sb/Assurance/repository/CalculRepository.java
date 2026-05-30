package com.sb.Assurance.repository;

import com.sb.Assurance.entities.Assurance;
import com.sb.Assurance.entities.Chevaux;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CalculRepository extends JpaRepository<Assurance, Integer> {

    @Query("select c from Chevaux c where c.CV = ?1")
    Optional<Chevaux> findChevauxByCV(int cv);

    @Query("select c.taux from Classe c where c.classe = ?1")
    double findTauxByClasse(int classe);

    @Query("select a from Assurance a where a.MF = ?1")
    Optional<Assurance> findByMF(int mf);
}
