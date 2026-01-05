package com.example.client.repositories;

import com.example.client.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository pour l'acces aux donnees des clients
 * @author Zineb
 */
@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

    List<Client> findByNomContainingIgnoreCase(String nom);

    @Query("SELECT c FROM Client c WHERE c.age >= :ageMin")
    List<Client> trouverClientsParAgeMinimum(Float ageMin);
}
