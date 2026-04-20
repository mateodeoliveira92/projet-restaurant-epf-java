package fr.epf.restaurant.model;

import fr.epf.restaurant.dao.CommandeClientDao.LigneDetail;
import java.util.List;
import java.util.ArrayList;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CommandeClient {
    public long id;
    public long clientId;
    public String statut;

    @JsonProperty("dateCommande")
    public String date;

    public List<LigneDetail> lignes = new ArrayList<>();
    public Client client = new Client();

    public static class Client {
        public String prenom;
        public String nom;

        public Client() {}
        public Client(String prenom, String nom) {
            this.prenom = prenom;
            this.nom = nom;
        }

        public String getNom() { return nom; }
        public String getPrenom() { return prenom; }
    }

    public CommandeClient() {}
    public CommandeClient(long id, long clientId, String statut) {
        this.id = id;
        this.clientId = clientId;
        this.statut = statut;
    }

    public long getId() { return id; }
    public long getClientId() { return clientId; }
    public String getStatut() { return statut; }
    public String getDate() { return date; }

    public List<LigneDetail> getLignes() {
        return lignes != null ? lignes : new ArrayList<>();
    }
    public Client getClient() { return client; }

    public void setId(long id) { this.id = id; }
    public void setClientId(long clientId) { this.clientId = clientId; }
    public void setStatut(String statut) { this.statut = statut; }
    public void setDate(String date) { this.date = date; }
    public void setLignes(List<LigneDetail> lignes) { this.lignes = lignes; }
    public void setClient(String prenom, String nom) { this.client = new Client(prenom, nom); }
}