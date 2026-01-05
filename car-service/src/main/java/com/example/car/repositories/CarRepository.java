package com.example.car.repositories;

import com.example.car.entities.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository pour l'acces aux donnees des voitures
 * @author Zineb
 */
@Repository
public interface CarRepository extends JpaRepository<Car, Long> {

    List<Car> findByClient_id(Long clientId);

    List<Car> findByBrandIgnoreCase(String marque);

    @Query("SELECT c FROM Car c WHERE c.matricule LIKE %:pattern%")
    List<Car> rechercherParMatricule(String pattern);
}
