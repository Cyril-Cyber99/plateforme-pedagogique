package portfolio.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Modèle représentant un chapitre du programme de mathématiques.
 */
public class Chapitre {

    private final String id;
    private final int numero;
    private final String titre;
    private final String theme; // ex: "Analyse", "Géométrie", "Probabilités"
    private final String description;
    private final List<RessourcePedagogique> ressources;

    public Chapitre(String id, int numero, String titre, String theme, String description) {
        this.id = id;
        this.numero = numero;
        this.titre = titre;
        this.theme = theme;
        this.description = description;
        this.ressources = new ArrayList<>();
    }

    public void ajouterRessource(RessourcePedagogique ressource) {
        this.ressources.add(ressource);
    }

    public String getId() {
        return id;
    }

    public int getNumero() {
        return numero;
    }

    public String getTitre() {
        return titre;
    }

    public String getTheme() {
        return theme;
    }

    public String getDescription() {
        return description;
    }

    public List<RessourcePedagogique> getRessources() {
        return ressources;
    }

    public List<RessourcePedagogique> getRessourcesParType(TypeRessource type) {
        List<RessourcePedagogique> filtre = new ArrayList<>();
        for (RessourcePedagogique r : ressources) {
            if (r.getType() == type) {
                filtre.add(r);
            }
        }
        return filtre;
    }
}
