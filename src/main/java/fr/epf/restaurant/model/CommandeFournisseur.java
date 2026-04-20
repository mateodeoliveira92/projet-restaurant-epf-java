package fr.epf.restaurant.model;

public class CommandeFournisseur {
    private long id;
    private long fournisseurId;
    private String statut;

    public CommandeFournisseur() {}

    public CommandeFournisseur(long id, long fournisseurId, String statut) {
        this.id = id;
        this.fournisseurId = fournisseurId;
        this.statut = statut;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getFournisseurId() {
        return fournisseurId;
    }

    public void setFournisseurId(long fournisseurId) {
        this.fournisseurId = fournisseurId;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    @Override
    public String toString() {
        return "CommandeFournisseur{" +
                "id=" + id +
                ", fournisseurId=" + fournisseurId +
                ", statut='" + statut + '\'' +
                '}';
    }
}