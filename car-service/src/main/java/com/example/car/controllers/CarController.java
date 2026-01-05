package com.example.car.controllers;

import com.example.car.entities.Car;
import com.example.car.models.CarResponse;
import com.example.car.services.CarService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controleur REST pour les operations sur les voitures
 * @author Zineb - Janvier 2026
 */
@RestController
@RequestMapping("/api/car")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CarController {

    private final CarService carService;

    @GetMapping
    public ResponseEntity<List<CarResponse>> listerVoitures() {
        List<CarResponse> voitures = carService.recupererToutesLesVoitures();
        return ResponseEntity.ok(voitures);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenirVoiture(@PathVariable Long id) {
        try {
            CarResponse voiture = carService.recupererVoitureParId(id);
            return ResponseEntity.ok(voiture);
        } catch (Exception e) {
            Map<String, String> erreur = new HashMap<>();
            erreur.put("message", e.getMessage());
            erreur.put("status", "NOT_FOUND");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erreur);
        }
    }

    @PostMapping
    public ResponseEntity<Car> creerVoiture(@RequestBody Car voiture) {
        Car nouvelleVoiture = carService.enregistrerVoiture(voiture);
        return ResponseEntity.status(HttpStatus.CREATED).body(nouvelleVoiture);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerVoiture(@PathVariable Long id) {
        carService.supprimerVoiture(id);
        return ResponseEntity.noContent().build();
    }
}
