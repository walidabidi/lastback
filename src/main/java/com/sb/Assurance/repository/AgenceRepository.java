package com.sb.Assurance.repository;

import com.sb.Assurance.entities.Agence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AgenceRepository extends JpaRepository<Agence, Long> {

    Optional<Agence> findByCode(Long code);

    @Query("select a from Agence a where a.actif = 1")
    List<Agence> findAllDebloquer();

    @Query("select a from Agence a where a.actif = 0")
    List<Agence> findAllBloquer();
}
