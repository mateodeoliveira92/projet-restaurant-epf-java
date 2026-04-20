package fr.epf.restaurant.dao;

import fr.epf.restaurant.model.CommandeClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.ArrayList;
import java.util.Objects;

@Repository
public class CommandeClientDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<CommandeClient> findAll() {
        String sql = "SELECT cc.id, cc.client_id, cc.statut, cc.date_commande, c.nom, c.prenom " +
                "FROM COMMANDE_CLIENT cc LEFT JOIN CLIENT c ON cc.client_id = c.id";
        List<CommandeClient> res = jdbcTemplate.query(sql, (rs, rowNum) -> mapRow(rs));
        for (CommandeClient c : res) {
            c.setLignes(findLignes(c.getId()));
        }
        return res;
    }

    public CommandeClient findById(long id) {
        String sql = "SELECT c.*, cl.nom, cl.prenom FROM COMMANDE_CLIENT c " +
                "JOIN CLIENT cl ON c.client_id = cl.id WHERE c.id = ?";
        List<CommandeClient> results = jdbcTemplate.query(sql, (rs, rowNum) -> mapRow(rs), id);
        if (results.isEmpty()) return null;

        CommandeClient cmd = results.get(0);
        List<LigneDetail> lignes = findLignes(id);
        if (lignes == null) {
            cmd.setLignes(new ArrayList<>());
        } else {
            lignes.removeIf(Objects::isNull);
            cmd.setLignes(lignes);
        }
        return cmd;
    }

    private CommandeClient mapRow(java.sql.ResultSet rs) throws java.sql.SQLException {
        CommandeClient c = new CommandeClient();
        c.setId(rs.getLong("id"));
        c.setClientId(rs.getLong("client_id"));
        c.setStatut(rs.getString("statut"));

        java.sql.Timestamp ts = rs.getTimestamp("date_commande");
        if (ts != null) c.setDate(ts.toInstant().toString());

        String nom = rs.getString("nom");
        String prenom = rs.getString("prenom");
        if (nom != null || prenom != null) {
            c.setClient(prenom, nom);
        }
        return c;
    }

    public long create(CommandeClient c) {
        jdbcTemplate.update(
                "INSERT INTO COMMANDE_CLIENT(client_id, statut, date_commande) VALUES(?, 'EN_ATTENTE', CURRENT_TIMESTAMP)",
                c.getClientId()
        );
        return jdbcTemplate.queryForObject("SELECT id FROM COMMANDE_CLIENT ORDER BY id DESC LIMIT 1", Long.class);
    }

    public void addLigne(long cmdId, long platId, int qte) {
        jdbcTemplate.update("INSERT INTO LIGNE_COMMANDE_CLIENT(commande_client_id, plat_id, quantite) VALUES(?, ?, ?)",
                cmdId, platId, qte);
    }

    public void updateStatut(long id, String statut) {
        jdbcTemplate.update("UPDATE COMMANDE_CLIENT SET statut = ? WHERE id = ?", statut, id);
    }

    public List<LigneDetail> findLignes(long cmdId) {
        String sql = "SELECT l.plat_id as platId, p.nom as nom, p.prix as prix, l.quantite as quantite " +
                "FROM LIGNE_COMMANDE_CLIENT l " +
                "JOIN PLAT p ON l.plat_id = p.id " +
                "WHERE l.commande_client_id = ?";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            LigneDetail ligne = new LigneDetail();
            ligne.platId = rs.getLong("platId");
            ligne.quantite = rs.getInt("quantite");

            Plat platObj = new Plat();
            platObj.id = rs.getLong("platId");
            platObj.nom = rs.getString("nom");
            platObj.prix = rs.getDouble("prix");

            ligne.plat = platObj;
            ligne.produit = platObj;

            return ligne;
        }, cmdId);
    }

    public void delete(long id) {
        jdbcTemplate.update("DELETE FROM LIGNE_COMMANDE_CLIENT WHERE commande_client_id = ?", id);
        jdbcTemplate.update("DELETE FROM COMMANDE_CLIENT WHERE id = ?", id);
    }


    public static class LigneDetail {
        public long platId;
        public int quantite;
        public Plat plat;
        public Plat produit;

        public LigneDetail() {}

        public long getPlatId() { return platId; }
        public int getQuantite() { return quantite; }
        public Plat getPlat() { return plat; }
        public Plat getProduit() { return produit; }
    }

    public static class Plat {
        public long id;
        public String nom;
        public double prix;

        public long getId() { return id; }
        public String getNom() { return nom; }
        public double getPrix() { return prix; }
    }
}