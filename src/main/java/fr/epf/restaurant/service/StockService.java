package fr.epf.restaurant.service;

import fr.epf.restaurant.dao.IngredientDao;
import fr.epf.restaurant.dto.AlerteStockDto;
import fr.epf.restaurant.model.Ingredient;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StockService {

    private final IngredientDao ingredientDao;

    public StockService(IngredientDao ingredientDao) {
        this.ingredientDao = ingredientDao;
    }


    public List<AlerteStockDto> verifierAlertes() {
        return ingredientDao.findAll().stream()
                .filter(i -> i.getStockActuel() < i.getSeuilAlerte())
                .map(this::mapToAlerteDto)
                .collect(Collectors.toList());
    }

    private AlerteStockDto mapToAlerteDto(Ingredient i) {
        AlerteStockDto dto = new AlerteStockDto();
        dto.setIngredientNom(i.getNom());
        dto.setStockActuel(i.getStockActuel());
        dto.setSeuilAlerte(i.getSeuilAlerte());

        double quantite;
        if (i.getSeuilAlerte() > i.getStockActuel()) {
            quantite = 2 * (i.getSeuilAlerte() - i.getStockActuel());
        } else {
            quantite = i.getSeuilAlerte();
        }

        dto.setQuantiteACommander(quantite);
        return dto;
    }


    public void modifierStock(Long ingredientId, double quantiteAModifier) {
        Ingredient ingredient = ingredientDao.findById(ingredientId);
        double nouveauStock = ingredient.getStockActuel() + quantiteAModifier;
        ingredientDao.updateStock(ingredientId, nouveauStock);
    }
}