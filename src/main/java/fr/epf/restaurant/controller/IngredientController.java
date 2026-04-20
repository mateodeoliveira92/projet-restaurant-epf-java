package fr.epf.restaurant.controller;

import fr.epf.restaurant.dao.IngredientDao;
import fr.epf.restaurant.dto.AlerteStockDto;
import fr.epf.restaurant.dto.RecommandationDto;
import fr.epf.restaurant.model.Ingredient;
import fr.epf.restaurant.service.StockService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ingredients")
@CrossOrigin(origins = "*")
public class IngredientController {

    private final IngredientDao ingredientDao;
    private final StockService stockService;

    public IngredientController(IngredientDao ingredientDao, StockService stockService) {
        this.ingredientDao = ingredientDao;
        this.stockService = stockService;
    }

    @GetMapping
    public List<Ingredient> getAll() {
        return ingredientDao.findAll();
    }

    @GetMapping("/alertes")
    public List<AlerteStockDto> getAlertes() {
        return stockService.verifierAlertes();
    }


    @GetMapping("/{id}/recommandation")
    public RecommandationDto getRecommandation(@PathVariable Long id) {
        Ingredient ing = ingredientDao.findById(id);

        double qteRecommandee = 0;
        if (ing.getStockActuel() < ing.getSeuilAlerte()) {
            qteRecommandee = 2 * (ing.getSeuilAlerte() - ing.getStockActuel());
        } else if (ing.getStockActuel() == ing.getSeuilAlerte()) {
            qteRecommandee = ing.getSeuilAlerte();
        }

        Map<String, Object> providerData = ingredientDao.findCheapestProvider(id);

        if (providerData == null) {
            return new RecommandationDto(null, "Aucun fournisseur", qteRecommandee, 0.0);
        }

        Long fId = ((Number) providerData.get("fournisseur_id")).longValue();
        String nom = String.valueOf(providerData.get("fournisseur_nom"));
        Number prixNum = (Number) providerData.get("prix_unitaire");
        double prix = (prixNum != null) ? prixNum.doubleValue() : 0.0;

        return new RecommandationDto(fId, nom, qteRecommandee, prix);
    }

    @GetMapping("/{id}/prix")
    public List<Map<String, Object>> getPrixParFournisseur(@PathVariable Long id) {
        return ingredientDao.findAllPricesForIngredient(id);
    }
}