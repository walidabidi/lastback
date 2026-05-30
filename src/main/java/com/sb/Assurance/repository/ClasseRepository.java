package com.sb.Assurance.repository;

import com.sb.Assurance.entities.Classe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClasseRepository extends JpaRepository<Classe, Integer> {

    @Query("select c.taux from Classe c where c.classe = ?1")
    double findTauxByClasse(int classe);

    @Query("select c from Classe c where c.classe = ?1")
    Optional<Classe> findByClasse(int classe);
}
