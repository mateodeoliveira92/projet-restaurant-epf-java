package fr.epf.restaurant.dao;

import fr.epf.restaurant.model.Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class ClientDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Client> findAll() {
        return jdbcTemplate.query(
                "SELECT id, nom, prenom, email, telephone FROM CLIENT",
                (rs, rowNum) -> new Client(
                        rs.getLong("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("email"),
                        rs.getString("telephone") // <--- AJOUT ICI
                )
        );
    }

    public Client findById(long id) {
        return jdbcTemplate.queryForObject(
                "SELECT id, nom, prenom, email, telephone FROM CLIENT WHERE id=?",
                (rs, rowNum) -> new Client(
                        rs.getLong("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("email"),
                        rs.getString("telephone") // <--- ET ICI
                ),
                id
        );
    }

    public long create(Client client) {
        jdbcTemplate.update(
                "INSERT INTO CLIENT(nom, prenom, email, telephone) VALUES(?, ?, ?, ?)",
                client.getNom(), client.getPrenom(), client.getEmail(), client.getTelephone()
        );
        return jdbcTemplate.queryForObject("SELECT MAX(id) FROM CLIENT", Long.class);
    }

    public void delete(long id) {
        jdbcTemplate.update("DELETE FROM CLIENT WHERE id=?", id);
    }
}