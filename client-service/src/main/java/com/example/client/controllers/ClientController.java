package com.example.client.controllers;

import com.example.client.entities.Client;
import com.example.client.services.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controleur REST pour les operations sur les clients
 * @author Zineb - Janvier 2026
 */
@RestController
@RequestMapping("/api/client")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ClientController {

    private final ClientService clientService;

    @GetMapping
    public ResponseEntity<List<Client>> listerClients() {
        List<Client> clients = clientService.recupererTousLesClients();
        return ResponseEntity.ok(clients);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenirClient(@PathVariable Long id) {
        try {
            Client client = clientService.recupererClientParId(id);
            return ResponseEntity.ok(client);
        } catch (Exception e) {
            Map<String, String> erreur = new HashMap<>();
            erreur.put("message", e.getMessage());
            erreur.put("status", "NOT_FOUND");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erreur);
        }
    }

    @PostMapping
    public ResponseEntity<Client> creerClient(@RequestBody Client client) {
        Client nouveauClient = clientService.sauvegarderClient(client);
        return ResponseEntity.status(HttpStatus.CREATED).body(nouveauClient);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerClient(@PathVariable Long id) {
        clientService.supprimerClient(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/count")
    public ResponseEntity<Map<String, Long>> compterClients() {
        Map<String, Long> resultat = new HashMap<>();
        resultat.put("total", clientService.compterClients());
        return ResponseEntity.ok(resultat);
    }
}
