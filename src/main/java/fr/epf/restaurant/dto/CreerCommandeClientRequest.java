package fr.epf.restaurant.dto;

import java.util.List;

public class CreerCommandeClientRequest {
    private long clientId;
    private List<LigneCommandeClientDto> lignes;

    public CreerCommandeClientRequest() {}

    public long getClientId() { return clientId; }
    public void setClientId(long clientId) { this.clientId = clientId; }

    public long getIdClient() { return clientId; }
    public void setIdClient(long idClient) { this.clientId = idClient; }

    public List<LigneCommandeClientDto> getLignes() { return lignes; }
    public void setLignes(List<LigneCommandeClientDto> lignes) { this.lignes = lignes; }
}