package com.example.discovertunisie;

import java.io.Serializable;

public class Site implements Serializable {
    private final int id;
    private final String nom, description, gouvernorat, categorie;
    private final double latitude, longitude;

    public Site(int id, String nom, String description, String gouvernorat,
                String categorie, double latitude, double longitude) {
        this.id = id;
        this.nom = nom;
        this.description = description;
        this.gouvernorat = gouvernorat;
        this.categorie = categorie;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getDescription() { return description; }
    public String getGouvernorat() { return gouvernorat; }
    public String getCategorie() { return categorie; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    private int[] gallery;

    public int[] getGallery() {
        if (gallery == null || gallery.length == 0) {
            return new int[]{};
        }
        return gallery;
    }

    public void setGallery(int[] gallery) {
        this.gallery = gallery;
    }
}