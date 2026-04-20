package fr.epf.restaurant.controller;

import fr.epf.restaurant.dao.CommandeClientDao;
import fr.epf.restaurant.model.CommandeClient;
import fr.epf.restaurant.dto.CreerCommandeClientRequest;
import fr.epf.restaurant.dto.LigneCommandeClientDto;
import fr.epf.restaurant.service.CommandeClientService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.util.List;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/commandes/client")
@CrossOrigin(origins = "*")
public class CommandeClientController {

    private final CommandeClientDao dao;
    private final CommandeClientService service;

    public CommandeClientController(CommandeClientDao dao, CommandeClientService service) {
        this.dao = dao;
        this.service = service;
    }

    @GetMapping
    public List<CommandeClient> getAll() {
        return dao.findAll();
    }

    @GetMapping("/{id}")
    public CommandeClient getById(@PathVariable Long id) {
        CommandeClient c = dao.findById(id);
        if (c == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Commande non trouvée");
        }
        return c;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CommandeClient create(@RequestBody CreerCommandeClientRequest request) {
        CommandeClient c = new CommandeClient();
        c.setClientId(request.getClientId());
        c.setStatut("EN_ATTENTE");

        long id = dao.create(c);

        if (request.getLignes() != null) {
            for (LigneCommandeClientDto l : request.getLignes()) {
                dao.addLigne(id, l.getPlatId(), l.getQuantite());
            }
        }

        CommandeClient creee = dao.findById(id);
        if (creee == null) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Erreur création");
        }
        return creee;
    }

    @PutMapping("/{id}/preparer")
    public void preparer(@PathVariable Long id) {
        service.preparerCommande(id);
    }

    // Corrigé : Marquer comme servie
    @PutMapping("/{id}/servir")
    public void servir(@PathVariable Long id) {
        dao.updateStatut(id, "SERVIE");
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        dao.delete(id);
    }
}