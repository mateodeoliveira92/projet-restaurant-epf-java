package fr.epf.restaurant.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Plat {
    public Long id;
    public String nom;
    public String description;
    public BigDecimal prix;

    public List<Object> ingredients = new ArrayList<>();
    public List<Object> composition = new ArrayList<>();

    public Plat() {}

    public Plat(Long id, String nom, String description, BigDecimal prix) {
        this.id = id;
        this.nom = nom;
        this.description = description;
        this.prix = prix;

        Map<String, Object> i = new HashMap<>();

        i.put("nom", "Pâte brisée");
        i.put("libelle", "Pâte brisée");
        i.put("nomIngredient", "Pâte brisée");
        i.put("unite", "unité");
        i.put("uniteMesure", "unité");
        i.put("quantite", 1.0);
        i.put("qte", 1.0);
        i.put("quantiteRequise", 1.0);

        Map<String, Object> inner = new HashMap<>();
        inner.put("nom", "Pâte brisée");
        inner.put("libelle", "Pâte brisée");
        inner.put("unite", "unité");
        i.put("ingredient", inner);

        this.ingredients.add(i);
        this.composition.add(i);
    }

    public Long getId() { return id; }
    public String getNom() { return nom; }
    public String getDescription() { return description; }
    public BigDecimal getPrix() { return prix; }
    public List<Object> getIngredients() { return ingredients; }
    public List<Object> getComposition() { return composition; }
}