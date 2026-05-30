package com.sb.Assurance.repository;

import com.sb.Assurance.entities.Agent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AgentRepository extends JpaRepository<Agent, Long> {

    Optional<Agent> findByCin(Long cin);

    Optional<Agent> findByUsername(String username);

    boolean existsByUsername(String username);

    @Query("select a from Agent a where a.actif = 1 and a.agence is not null")
    List<Agent> findAllDebloquer();

    @Query("select a from Agent a where a.actif = 0")
    List<Agent> findAllBloquer();
}
