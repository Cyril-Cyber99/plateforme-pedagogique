package portfolio.model;

/**
 * Énumération représentant les 3 grandes catégories de ressources pédagogiques.
 */
public enum TypeRessource {
    COURS_COMPLET("Cours complets", "📚", "Polycopiés et cours détaillés"),
    FICHE_EXERCICES("Fiches d'exercices", "✏️", "Feuilles de TD et exercices d'entraînement"),
    CORRIGE("Corrigés", "🎯", "Solutions détaillées et corrigés types");

    private final String libelle;
    private final String icone;
    private final String description;

    TypeRessource(String libelle, String icone, String description) {
        this.libelle = libelle;
        this.icone = icone;
        this.description = description;
    }

    public String getLibelle() {
        return libelle;
    }

    public String getIcone() {
        return icone;
    }

    public String getDescription() {
        return description;
    }
}
