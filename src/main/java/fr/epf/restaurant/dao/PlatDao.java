package fr.epf.restaurant.dao;

import fr.epf.restaurant.model.Plat;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class PlatDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Plat> findAll() {
        return jdbcTemplate.query(
                "SELECT * FROM PLAT",
                (rs, rowNum) -> new Plat(
                        rs.getLong("id"),
                        rs.getString("nom"),
                        rs.getString("description"),
                        rs.getBigDecimal("prix")
                )
        );
    }

    public Plat findById(long id) {
        try {
            return jdbcTemplate.queryForObject(
                    "SELECT * FROM PLAT WHERE id=?",
                    (rs, rowNum) -> new Plat(
                            rs.getLong("id"),
                            rs.getString("nom"),
                            rs.getString("description"),
                            rs.getBigDecimal("prix")
                    ),
                    id
            );
        } catch (Exception e) {
            return null;
        }
    }

    public List<CompositionRow> getComposition(long platId) {
        return jdbcTemplate.query(
                "SELECT ingredient_id, quantite_requise FROM PLAT_INGREDIENT WHERE plat_id = ?",
                (rs, rowNum) -> new CompositionRow(
                        rs.getLong("ingredient_id"),
                        rs.getDouble("quantite_requise")
                ),
                platId
        );
    }

    public long create(Plat plat) {
        jdbcTemplate.update(
                "INSERT INTO PLAT(nom, description, prix) VALUES(?, ?, ?)",
                plat.getNom(), plat.getDescription(), plat.getPrix()
        );
        return jdbcTemplate.queryForObject("SELECT MAX(id) FROM PLAT", Long.class);
    }

    public void delete(long id) {
        jdbcTemplate.update("DELETE FROM PLAT WHERE id=?", id);
    }

    public static class CompositionRow {
        public Long ingredientId;
        public double quantiteRequise;
        public CompositionRow(Long id, double q) {
            this.ingredientId = id;
            this.quantiteRequise = q;
        }
    }
}