package fr.epf.restaurant.service;

import fr.epf.restaurant.dao.CommandeClientDao;
import fr.epf.restaurant.dao.PlatDao;
import fr.epf.restaurant.dao.IngredientDao;
import fr.epf.restaurant.model.Ingredient;
import fr.epf.restaurant.model.CommandeClient;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class CommandeClientService {

    private final CommandeClientDao commandeClientDao;
    private final PlatDao platDao;
    private final IngredientDao ingredientDao;

    public CommandeClientService(CommandeClientDao commandeClientDao, PlatDao platDao, IngredientDao ingredientDao) {
        this.commandeClientDao = commandeClientDao;
        this.platDao = platDao;
        this.ingredientDao = ingredientDao;
    }

    @Transactional
    public void preparerCommande(long commandeId) {
        CommandeClient commande = commandeClientDao.findById(commandeId);
        if (commande == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);

        List<CommandeClientDao.LigneDetail> lignes = commandeClientDao.findLignes(commandeId);
        if (lignes == null || lignes.isEmpty()) return;

        for (CommandeClientDao.LigneDetail ligne : lignes) {
            List<PlatDao.CompositionRow> composition = platDao.getComposition(ligne.platId);
            if (composition == null) continue;

            for (PlatDao.CompositionRow compo : composition) {
                Ingredient ing = ingredientDao.findById(compo.ingredientId);
                if (ing == null) continue;

                double besoin = compo.quantiteRequise * ligne.quantite;
                if (ing.getStockActuel() < besoin) {
                    throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY, "Stock insuffisant");
                }
            }
        }

        for (CommandeClientDao.LigneDetail ligne : lignes) {
            List<PlatDao.CompositionRow> composition = platDao.getComposition(ligne.platId);
            for (PlatDao.CompositionRow compo : composition) {
                Ingredient ing = ingredientDao.findById(compo.ingredientId);
                ingredientDao.updateStock(ing.getId(), ing.getStockActuel() - (compo.quantiteRequise * ligne.quantite));
            }
        }

        commandeClientDao.updateStatut(commandeId, "EN_PREPARATION");
    }
}