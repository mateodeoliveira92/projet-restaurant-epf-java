package fr.epf.restaurant.dto;

public class AlerteStockDto {
    private String ingredientNom;
    private double stockActuel;
    private double seuilAlerte;
    private double quantiteACommander;

    public AlerteStockDto() {
    }

    public String getIngredientNom() {
        return ingredientNom;
    }

    public void setIngredientNom(String ingredientNom) {
        this.ingredientNom = ingredientNom;
    }

    public double getStockActuel() {
        return stockActuel;
    }

    public void setStockActuel(double stockActuel) {
        this.stockActuel = stockActuel;
    }

    public double getSeuilAlerte() {
        return seuilAlerte;
    }

    public void setSeuilAlerte(double seuilAlerte) {
        this.seuilAlerte = seuilAlerte;
    }

    public double getQuantiteACommander() {
        return quantiteACommander;
    }

    public void setQuantiteACommander(double quantiteACommander) {
        this.quantiteACommander = quantiteACommander;
    }
}