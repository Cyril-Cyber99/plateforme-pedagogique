package portfolio.model;

/**
 * Modèle représentant un document téléchargeable ou consultable.
 */
public class RessourcePedagogique {

    private final String id;
    private final String titre;
    private final TypeRessource type;
    private final String description;
    private final String cheminFichier;
    private final String format;

    public RessourcePedagogique(String id, String titre, TypeRessource type, String description, String cheminFichier, String format) {
        this.id = id;
        this.titre = titre;
        this.type = type;
        this.description = description;
        this.cheminFichier = cheminFichier;
        this.format = format != null ? format : "PDF";
    }

    public String getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public TypeRessource getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    public String getCheminFichier() {
        return cheminFichier;
    }

    public String getFormat() {
        return format;
    }
}
