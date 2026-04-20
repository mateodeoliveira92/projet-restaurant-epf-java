package fr.epf.restaurant.dao;

import fr.epf.restaurant.model.Fournisseur;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class FournisseurDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Fournisseur> findAll() {
        return jdbcTemplate.query(
                "SELECT id, nom, contact, email FROM FOURNISSEUR",
                (rs, rowNum) -> new Fournisseur(
                        rs.getLong("id"),
                        rs.getString("nom"),
                        rs.getString("contact"),
                        rs.getString("email")
                )
        );
    }


    public List<Map<String, Object>> findCatalogueByFournisseur(long fournisseurId) {
        String sql = "SELECT i.id as \"ingredientId\", " +
                "i.nom as \"ingredientNom\", " +
                "fi.prix_unitaire as \"prixUnitaire\", " +
                "i.unite as \"ingredientUnite\" " +
                "FROM FOURNISSEUR_INGREDIENT fi " +
                "JOIN INGREDIENT i ON fi.ingredient_id = i.id " +
                "WHERE fi.fournisseur_id = ?";

        return jdbcTemplate.queryForList(sql, fournisseurId);
    }
}