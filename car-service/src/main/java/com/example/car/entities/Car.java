package com.example.car.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entite representant une voiture dans le systeme
 * @author Zineb - TP Microservices
 */
@Entity
@Table(name = "voitures")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "marque", nullable = false)
    private String brand;

    @Column(name = "modele")
    private String model;

    @Column(name = "immatriculation", unique = true)
    private String matricule;

    @Column(name = "id_proprietaire")
    private Long client_id;
}
