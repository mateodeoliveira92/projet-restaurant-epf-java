package fr.epf.restaurant.dto;

public class LigneCommandeClientDto {
    private long platId;
    private int quantite;

    public LigneCommandeClientDto() {}

    public long getPlatId() { return platId; }
    public void setPlatId(long platId) { this.platId = platId; }

    public long getIdPlat() { return platId; }
    public void setIdPlat(long idPlat) { this.platId = idPlat; }

    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }
}