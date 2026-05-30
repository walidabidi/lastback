package com.sb.Assurance.repository;

import com.sb.Assurance.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

    Optional<Client> findByCin(Long cin);

    @Query("select c from Client c where c.actif = 1")
    List<Client> findAllDebloquer();

    @Query("select c from Client c where c.actif = 0")
    List<Client> findAllBloquer();
}
