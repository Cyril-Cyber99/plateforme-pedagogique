package portfolio.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Modèle représentant une classe scolaire (ex: "6e", "3e", "Première S1", etc.).
 */
public class ClasseScolaire {

    private final String id;
    private final String nom;
    private final String niveau; // "college" ou "lycee"
    private final String serie;  // "Générale", "S1", "S2", "L", etc.
    private final String description;
    private final List<Chapitre> chapitres;

    public ClasseScolaire(String id, String nom, String niveau, String serie, String description) {
        this.id = id;
        this.nom = nom;
        this.niveau = niveau;
        this.serie = serie;
        this.description = description;
        this.chapitres = new ArrayList<>();
    }

    public void ajouterChapitre(Chapitre chapitre) {
        this.chapitres.add(chapitre);
    }

    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getNiveau() {
        return niveau;
    }

    public String getSerie() {
        return serie;
    }

    public String getDescription() {
        return description;
    }

    public List<Chapitre> getChapitres() {
        return chapitres;
    }
}
