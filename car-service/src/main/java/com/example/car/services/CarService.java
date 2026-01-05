package com.example.car.services;

import com.example.car.entities.Car;
import com.example.car.models.CarResponse;
import com.example.car.models.Client;
import com.example.car.repositories.CarRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service metier pour la gestion des voitures
 * @author Zineb - Janvier 2026
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class CarService {

    private final CarRepository carRepository;
    private final RestTemplate restTemplate;

    @Value("${app.client-service-url}")
    private String clientServiceUrl;

    public List<CarResponse> recupererToutesLesVoitures() {
        log.info("Recuperation de toutes les voitures");
        return carRepository.findAll().stream()
                .map(this::construireReponseVoiture)
                .collect(Collectors.toList());
    }

    public CarResponse recupererVoitureParId(Long id) throws Exception {
        log.info("Recherche de la voiture avec id: {}", id);
        Car voiture = carRepository.findById(id)
                .orElseThrow(() -> new Exception("Voiture introuvable pour l'id: " + id));
        return construireReponseVoiture(voiture);
    }

    public Car enregistrerVoiture(Car voiture) {
        log.info("Enregistrement de la voiture: {} {}", voiture.getBrand(), voiture.getModel());
        return carRepository.save(voiture);
    }

    public void supprimerVoiture(Long id) {
        log.info("Suppression de la voiture id: {}", id);
        carRepository.deleteById(id);
    }

    private CarResponse construireReponseVoiture(Car voiture) {
        Client proprietaire = null;
        if (voiture.getClient_id() != null) {
            try {
                proprietaire = restTemplate.getForObject(
                        clientServiceUrl + voiture.getClient_id(),
                        Client.class);
                log.debug("Client recupere: {}", proprietaire);
            } catch (Exception ex) {
                log.warn("Impossible de recuperer le client {}: {}", voiture.getClient_id(), ex.getMessage());
            }
        }

        return CarResponse.builder()
                .id(voiture.getId())
                .brand(voiture.getBrand())
                .model(voiture.getModel())
                .matricule(voiture.getMatricule())
                .client(proprietaire)
                .build();
    }
}

                .build();
    }
}
