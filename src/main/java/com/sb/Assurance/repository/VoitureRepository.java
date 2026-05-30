package com.sb.Assurance.repository;

import com.sb.Assurance.entities.Voiture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VoitureRepository extends JpaRepository<Voiture, Long> {

    Optional<Voiture> findByMatricule(String matricule);
}
