package fr.epf.restaurant.dao;

import fr.epf.restaurant.model.Ingredient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@Repository
public class IngredientDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Ingredient> findAll() {
        return jdbcTemplate.query(
                "SELECT * FROM INGREDIENT",
                (rs, rowNum) -> new Ingredient(
                        rs.getLong("id"),
                        rs.getString("nom"),
                        rs.getString("unite"),
                        rs.getDouble("stock_actuel"),
                        rs.getDouble("seuil_alerte")
                )
        );
    }

    // Utilisé par /api/ingredients/{id}/prix
    public List<Map<String, Object>> findAllPricesForIngredient(long ingredientId) {
        String sql = "SELECT f.id as \"fournisseurId\", " +
                "f.nom as \"fournisseurNom\", " +
                "fi.prix_unitaire as \"prixUnitaire\" " +
                "FROM FOURNISSEUR_INGREDIENT fi " +
                "JOIN FOURNISSEUR f ON fi.fournisseur_id = f.id " +
                "WHERE fi.ingredient_id = ?";
        try {
            return jdbcTemplate.queryForList(sql, ingredientId);
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }

    // Utilisé par /api/ingredients/{id}/recommandation
    public Map<String, Object> findCheapestProvider(long ingredientId) {
        String sql = "SELECT f.id as fournisseur_id, f.nom as fournisseur_nom, fi.prix_unitaire " +
                "FROM FOURNISSEUR_INGREDIENT fi " +
                "JOIN FOURNISSEUR f ON fi.fournisseur_id = f.id " +
                "WHERE fi.ingredient_id = ? " +
                "ORDER BY fi.prix_unitaire ASC LIMIT 1";
        try {
            return jdbcTemplate.queryForMap(sql, ingredientId);
        } catch (Exception e) {
            return null;
        }
    }

    public Ingredient findById(long id) {
        return jdbcTemplate.queryForObject(
                "SELECT * FROM INGREDIENT WHERE id=?",
                (rs, rowNum) -> new Ingredient(
                        rs.getLong("id"),
                        rs.getString("nom"),
                        rs.getString("unite"),
                        rs.getDouble("stock_actuel"),
                        rs.getDouble("seuil_alerte")
                ),
                id
        );
    }

    public void updateStock(long id, double nouveauStock) {
        jdbcTemplate.update("UPDATE INGREDIENT SET stock_actuel = ? WHERE id = ?", nouveauStock, id);
    }
}
