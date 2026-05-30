package com.sb.Assurance.repository;

import com.sb.Assurance.entities.Taxi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TaxiRepository extends JpaRepository<Taxi, Integer> {

    @Query("select t from Taxi t where t.MF = ?1")
    Optional<Taxi> findByMF(int mf);

    @Query("select c.taux from Classe c where c.classe = ?1")
    double findTauxByClasse(int classe);
}
