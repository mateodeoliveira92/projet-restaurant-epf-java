package fr.epf.restaurant.service;

import fr.epf.restaurant.dao.CommandeFournisseurDao;
import fr.epf.restaurant.dao.IngredientDao;
import fr.epf.restaurant.model.Ingredient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CommandeFournisseurService {

    private final CommandeFournisseurDao dao;
    private final IngredientDao ingredientDao;

    public CommandeFournisseurService(CommandeFournisseurDao dao, IngredientDao ingredientDao) {
        this.dao = dao;
        this.ingredientDao = ingredientDao;
    }

    @Transactional
    public void recevoirCommande(long id) {
        CommandeFournisseurDao.CommandeFournisseurDetail commande = dao.findById(id);

        if (commande == null) return;

        if (commande.getLignes() != null) {
            for (CommandeFournisseurDao.LigneDetail ligne : commande.getLignes()) {
                Ingredient ing = ingredientDao.findById(ligne.getIngredientId());
                if (ing != null) {
                    double nouveauStock = ing.getStockActuel() + ligne.getQuantite();
                    ingredientDao.updateStock(ing.getId(), nouveauStock);
                }
            }
        }

        dao.updateStatut(id, "RECUE");
    }
}