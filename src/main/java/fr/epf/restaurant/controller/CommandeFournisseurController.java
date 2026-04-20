package fr.epf.restaurant.controller;

import fr.epf.restaurant.dao.CommandeFournisseurDao;
import fr.epf.restaurant.service.CommandeFournisseurService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/commandes/fournisseur")
@CrossOrigin(origins = "*")
public class CommandeFournisseurController {

    private final CommandeFournisseurDao dao;
    private final CommandeFournisseurService service;

    public CommandeFournisseurController(CommandeFournisseurDao dao, CommandeFournisseurService service) {
        this.dao = dao;
        this.service = service;
    }

    @GetMapping
    public List<CommandeFournisseurDao.CommandeFournisseurDetail> getAll() {
        return dao.findAll();
    }

    @GetMapping("/{id}")
    public CommandeFournisseurDao.CommandeFournisseurDetail getById(@PathVariable Long id) {
        CommandeFournisseurDao.CommandeFournisseurDetail c = dao.findById(id);
        if (c == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Commande non trouvée");
        }
        return c;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CommandeFournisseurDao.CommandeFournisseurDetail create(@RequestBody Map<String, Object> body) {
        try {
            Object fIdObj = body.get("fournisseurId");
            if (fIdObj == null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "fournisseurId manquant");
            long fournisseurId = ((Number) fIdObj).longValue();

            long id = dao.create(fournisseurId, "EN_ATTENTE");

            List<Map<String, Object>> lignes = (List<Map<String, Object>>) body.get("lignes");
            if (lignes != null) {
                for (Map<String, Object> ligne : lignes) {
                    long ingredientId = ((Number) ligne.get("ingredientId")).longValue();
                    double quantite = ((Number) ligne.get("quantite")).doubleValue();
                    double prix = ((Number) ligne.get("prixUnitaire")).doubleValue();
                    dao.addLigne(id, ingredientId, quantite, prix);
                }
            }

            CommandeFournisseurDao.CommandeFournisseurDetail creee = dao.findById(id);
            if (creee == null) throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR);

            return creee;
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Format de données invalide", e);
        }
    }

    @PutMapping("/{id}/envoyer")
    public void envoyer(@PathVariable Long id) {
        dao.updateStatut(id, "ENVOYEE");
    }

    @PutMapping("/{id}/recevoir")
    public void recevoir(@PathVariable Long id) {
        service.recevoirCommande(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        dao.delete(id);
    }
}