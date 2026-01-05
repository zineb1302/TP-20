package com.example.client.services;

import com.example.client.entities.Client;
import com.example.client.repositories.ClientRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service metier pour la gestion des clients
 * @author Zineb
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ClientService {

    private final ClientRepository clientRepository;

    public List<Client> recupererTousLesClients() {
        log.info("Recuperation de tous les clients");
        return clientRepository.findAll();
    }

    public Client recupererClientParId(Long id) throws Exception {
        log.info("Recherche du client avec id: {}", id);
        return clientRepository.findById(id)
                .orElseThrow(() -> new Exception("Aucun client trouve avec l'identifiant: " + id));
    }

    public Client sauvegarderClient(Client client) {
        log.info("Sauvegarde du client: {}", client.getNom());
        return clientRepository.save(client);
    }

    public void supprimerClient(Long id) {
        log.info("Suppression du client avec id: {}", id);
        clientRepository.deleteById(id);
    }

    public long compterClients() {
        return clientRepository.count();
    }
}
