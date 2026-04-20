package fr.epf.restaurant.dto;

public class RecommandationDto {
    private Long fournisseurId;
    private String fournisseurNom;
    private double quantiteRecommandee;
    private double prixUnitaire;

    public RecommandationDto(Long fournisseurId, String fournisseurNom, double quantiteRecommandee, double prixUnitaire) {
        this.fournisseurId = fournisseurId;
        this.fournisseurNom = fournisseurNom;
        this.quantiteRecommandee = quantiteRecommandee;
        this.prixUnitaire = prixUnitaire;
    }

    public Long getFournisseurId() { return fournisseurId; }
    public String getFournisseurNom() { return fournisseurNom; }
    public double getQuantiteRecommandee() { return quantiteRecommandee; }
    public double getPrixUnitaire() { return prixUnitaire; }
}