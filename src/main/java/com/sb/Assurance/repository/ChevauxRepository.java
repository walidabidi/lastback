package com.sb.Assurance.repository;

import com.sb.Assurance.entities.Chevaux;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ChevauxRepository extends JpaRepository<Chevaux, Integer> {

    @Query("select c from Chevaux c where c.CV = ?1")
    Optional<Chevaux> findByCV(int cv);
}
