package fr.epf.restaurant.dao;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@Repository
public class CommandeFournisseurDao {

    private final JdbcTemplate jdbcTemplate;

    public CommandeFournisseurDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<CommandeFournisseurDetail> findAll() {
        String sql = "SELECT cf.*, f.nom as fournisseur_nom FROM COMMANDE_FOURNISSEUR cf " +
                "LEFT JOIN FOURNISSEUR f ON cf.fournisseur_id = f.id";
        List<CommandeFournisseurDetail> res = jdbcTemplate.query(sql, (rs, rowNum) -> mapRow(rs));
        for (CommandeFournisseurDetail d : res) {
            d.setLignes(findLignes(d.getId()));
        }
        return res;
    }

    public CommandeFournisseurDetail findById(long id) {
        String sql = "SELECT cf.*, f.nom as fournisseur_nom FROM COMMANDE_FOURNISSEUR cf " +
                "LEFT JOIN FOURNISSEUR f ON cf.fournisseur_id = f.id WHERE cf.id = ?";
        List<CommandeFournisseurDetail> results = jdbcTemplate.query(sql, (rs, rowNum) -> mapRow(rs), id);
        if (results.isEmpty()) return null;

        CommandeFournisseurDetail d = results.get(0);
        d.setLignes(findLignes(id));
        return d;
    }

    private CommandeFournisseurDetail mapRow(java.sql.ResultSet rs) throws java.sql.SQLException {
        CommandeFournisseurDetail d = new CommandeFournisseurDetail(); // Ici on utilise 'd'
        d.setId(rs.getLong("id"));
        d.setFournisseurId(rs.getLong("fournisseur_id"));
        d.setFournisseurNom(rs.getString("fournisseur_nom"));
        d.setStatut(rs.getString("statut"));

        java.sql.Timestamp ts = rs.getTimestamp("date_commande");
        if (ts != null) {
            d.setDateCommande(ts.toLocalDateTime());
            d.setDate(ts.toInstant().toString());
        }
        return d;
    }

    public long create(long fournisseurId, String statut) {
        jdbcTemplate.update(
                "INSERT INTO COMMANDE_FOURNISSEUR (fournisseur_id, statut, date_commande) VALUES (?, 'EN_ATTENTE', CURRENT_TIMESTAMP)",
                fournisseurId
        );

        return jdbcTemplate.queryForObject("SELECT id FROM COMMANDE_FOURNISSEUR ORDER BY id DESC LIMIT 1", Long.class);
    }

    public void addLigne(long cmdId, long ingredientId, double quantite, double prix) {
        jdbcTemplate.update("INSERT INTO LIGNE_COMMANDE_FOURNISSEUR (commande_fournisseur_id, ingredient_id, quantite_commandee, prix_unitaire) VALUES (?, ?, ?, ?)",
                cmdId, ingredientId, quantite, prix);
    }

    public List<LigneDetail> findLignes(long cmdId) {
        String sql = "SELECT l.ingredient_id, i.nom as nom, l.quantite_commandee, l.prix_unitaire " +
                "FROM LIGNE_COMMANDE_FOURNISSEUR l " +
                "JOIN INGREDIENT i ON l.ingredient_id = i.id WHERE l.commande_fournisseur_id = ?";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            LigneDetail l = new LigneDetail();
            l.setIngredientId(rs.getLong("ingredient_id"));
            l.setNom(rs.getString("nom"));
            l.setQuantite(rs.getDouble("quantite_commandee"));
            l.setPrixUnitaire(rs.getDouble("prix_unitaire"));
            return l;
        }, cmdId);
    }

    public void updateStatut(long id, String statut) {
        jdbcTemplate.update("UPDATE COMMANDE_FOURNISSEUR SET statut = ? WHERE id = ?", statut, id);
    }

    public void delete(long id) {
        jdbcTemplate.update("DELETE FROM LIGNE_COMMANDE_FOURNISSEUR WHERE commande_fournisseur_id = ?", id);
        jdbcTemplate.update("DELETE FROM COMMANDE_FOURNISSEUR WHERE id = ?", id);
    }

    public static class CommandeFournisseurDetail {
        private Long id;
        private Long fournisseurId;
        private String fournisseurNom;
        private String statut;
        private LocalDateTime dateCommande;
        private String date;
        public List<LigneDetail> lignes = new java.util.ArrayList<>();

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public Long getFournisseurId() {
            return fournisseurId;
        }

        public void setFournisseurId(Long fournisseurId) {
            this.fournisseurId = fournisseurId;
        }

        public String getFournisseurNom() {
            return fournisseurNom;
        }

        public void setFournisseurNom(String fournisseurNom) {
            this.fournisseurNom = fournisseurNom;
        }


        public Map<String, Object> getFournisseur() {
            Map<String, Object> f = new HashMap<>();
            f.put("id", this.fournisseurId);
            f.put("nom", this.fournisseurNom);
            return f;
        }

        public String getStatut() {
            return statut;
        }

        public void setStatut(String statut) {
            this.statut = statut;
        }

        public LocalDateTime getDateCommande() {
            return dateCommande;
        }

        public void setDateCommande(LocalDateTime dateCommande) {
            this.dateCommande = dateCommande;
        }

        public String getDate() {
            return date;
        }

        public void setDate(String date) {
            this.date = date;
        }

        public List<LigneDetail> getLignes() {
            return lignes;
        }

        public void setLignes(List<LigneDetail> lignes) {
            this.lignes = lignes;
        }
    }

    public static class LigneDetail {
        public Long ingredientId;
        public String nom;
        public Double quantite;
        public Double prixUnitaire;
        public Long getIngredientId() {
            return ingredientId;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("prix")
        public Double getPrix() {
            return prixUnitaire;
        }

        public String getNom() {
            return nom;
        }

        public Double getQuantite() {
            return quantite;
        }

        public Double getPrixUnitaire() {
            return prixUnitaire;
        }

        public void setIngredientId(Long id) {
            this.ingredientId = id;
        }

        public void setNom(String nom) {
            this.nom = nom;
        }

        public void setQuantite(Double q) {
            this.quantite = q;
        }

        public void setPrixUnitaire(Double p) {
            this.prixUnitaire = p;
        }
    }
}