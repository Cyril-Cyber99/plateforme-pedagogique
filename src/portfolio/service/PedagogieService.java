package portfolio.service;

import portfolio.model.Chapitre;
import portfolio.model.ClasseScolaire;
import portfolio.model.RessourcePedagogique;
import portfolio.model.TypeRessource;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Service centralisant le catalogue pédagogique des mathématiques (Collège & Lycée).
 * Fournit les programmes scolaires, chapitres, cours, exercices et corrigés.
 */
public class PedagogieService {

    private static final PedagogieService INSTANCE = new PedagogieService();
    private final List<ClasseScolaire> classes;

    private PedagogieService() {
        this.classes = new ArrayList<>();
        initialiserCatalogue();
    }

    public static PedagogieService getInstance() {
        return INSTANCE;
    }

    public List<ClasseScolaire> getToutesLesClasses() {
        return Collections.unmodifiableList(classes);
    }

    public List<ClasseScolaire> getClassesParNiveau(String niveau) {
        List<ClasseScolaire> result = new ArrayList<>();
        for (ClasseScolaire c : classes) {
            if (c.getNiveau().equalsIgnoreCase(niveau)) {
                result.add(c);
            }
        }
        return result;
    }

    public ClasseScolaire getClasseParId(String id) {
        for (ClasseScolaire c : classes) {
            if (c.getId().equalsIgnoreCase(id)) {
                return c;
            }
        }
        return null;
    }

    /**
     * Initialise les données pédagogiques complètes pour chaque niveau et série.
     */
    private void initialiserCatalogue() {
        // ====================================================================
        // COLLÈGE : 6e, 5e, 4e, 3e
        // ====================================================================

        // --- 6ème ---
        ClasseScolaire c6 = new ClasseScolaire("6e", "6ème", "college", "Cycle 3", "Consolidation des bases du calcul et découverte de la géométrie plane.");
        ajouterChapitreStandard(c6, 1, "Nombres entiers et décimaux", "Nombres & Calculs", "Écritures, comparaison, opérations et résolution de problèmes.", "6e_ch1");
        ajouterChapitreStandard(c6, 2, "Fractions et partages", "Nombres & Calculs", "Notion de quotient, partage et représentations graphiques.", "6e_ch2");
        ajouterChapitreStandard(c6, 3, "Proportionnalité et pourcentages", "Organisation de données", "Tableaux, coefficient de proportionnalité et calculs simples.", "6e_ch3");
        ajouterChapitreStandard(c6, 4, "Droites, segments et cercles", "Géométrie", "Perpendiculaires, parallèles, médiatrice et propriétés.", "6e_ch4");
        ajouterChapitreStandard(c6, 5, "Périmètres, aires et volumes", "Grandeurs & Mesures", "Formules usuelles et conversions d'unités.", "6e_ch5");
        classes.add(c6);

        // --- 5ème ---
        ClasseScolaire c5 = new ClasseScolaire("5e", "5ème", "college", "Cycle 4", "Découverte des nombres relatifs, du calcul littéral et des triangles.");
        ajouterChapitreStandard(c5, 1, "Nombres relatifs et repérage", "Nombres & Calculs", "Addition, soustraction et repérage sur une droite graduée.", "5e_ch1");
        ajouterChapitreStandard(c5, 2, "Fractions et opérations", "Nombres & Calculs", "Somme et produit de fractions de même dénominateur.", "5e_ch2");
        ajouterChapitreStandard(c5, 3, "Initiation au calcul littéral", "Algèbre", "Produire une formule, tester une égalité et simplifier.", "5e_ch3");
        ajouterChapitreStandard(c5, 4, "Triangles et angles", "Géométrie", "Somme des angles d'un triangle et inégalité triangulaire.", "5e_ch4");
        ajouterChapitreStandard(c5, 5, "Statistiques et probabilités", "Données & Hasard", "Effectifs, fréquences, moyennes et notions de probabilités.", "5e_ch5");
        classes.add(c5);

        // --- 4ème ---
        ClasseScolaire c4 = new ClasseScolaire("4e", "4ème", "college", "Cycle 4", "Puissances, théorème de Pythagore et équations du premier degré.");
        ajouterChapitreStandard(c4, 1, "Puissances et notation scientifique", "Nombres & Calculs", "Règles de calcul sur les puissances de 10 et notation.", "4e_ch1");
        ajouterChapitreStandard(c4, 2, "Calcul littéral et développement", "Algèbre", "Distributivité simple, double et factorisation de base.", "4e_ch2");
        ajouterChapitreStandard(c4, 3, "Équations du premier degré", "Algèbre", "Résolution d'équations à une inconnue et problèmes concrets.", "4e_ch3");
        ajouterChapitreStandard(c4, 4, "Théorème de Pythagore & Réciproque", "Géométrie", "Calcul de la longueur de l'hypoténuse et démonstration de triangle rectangle.", "4e_ch4");
        ajouterChapitreStandard(c4, 5, "Transformations du plan", "Géométrie", "Translations, rotations et homothéties.", "4e_ch5");
        classes.add(c4);

        // --- 3ème ---
        ClasseScolaire c3 = new ClasseScolaire("3e", "3ème", "college", "Brevet", "Préparation intensive au Diplôme National du Brevet (DNB).");
        ajouterChapitreStandard(c3, 1, "Arithmétique et Nombres Premiers", "Nombres & Calculs", "Diviseurs, décomposition en facteurs premiers et fractions irréductibles.", "3e_ch1");
        ajouterChapitreStandard(c3, 2, "Calcul littéral et Identités Remarquables", "Algèbre", "Développement, factorisation et équations-produits.", "3e_ch2");
        ajouterChapitreStandard(c3, 3, "Théorème de Thalès & Réciproque", "Géométrie", "Rapports de longueurs, agrandissement-réduction et parallélisme.", "3e_ch3");
        ajouterChapitreStandard(c3, 4, "Trigonométrie dans le triangle rectangle", "Géométrie", "Cosinus, sinus, tangente et calculs d'angles.", "3e_ch4");
        ajouterChapitreStandard(c3, 5, "Fonctions linéaires et affines", "Analyse", "Expression algébrique, coefficients et représentations graphiques.", "3e_ch5");
        ajouterChapitreStandard(c3, 6, "Probabilités et arbres pondérés", "Probabilités", "Événements, arbres de probabilités et calculs d'espérance.", "3e_ch6");
        classes.add(c3);

        // ====================================================================
        // LYCÉE : SECONDE, PREMIÈRE, TERMINALE (Séries S1, S2, L)
        // ====================================================================

        // --- Seconde S ---
        ClasseScolaire s2s = new ClasseScolaire("2nde-s", "Seconde S", "lycee", "Scientifique", "Enseignement scientifique renforcé : rigueur de calcul et géométrie vectorielle.");
        ajouterChapitreStandard(s2s, 1, "Ensembles de nombres et calcul algébrique", "Algèbre", "Intervalles, racines carrées, valeur absolue et identités.", "2s_ch1");
        ajouterChapitreStandard(s2s, 2, "Généralités sur les fonctions et variations", "Analyse", "Domaine de définition, parité, sens de variation et extrémums.", "2s_ch2");
        ajouterChapitreStandard(s2s, 3, "Vecteurs du plan et repérage", "Géométrie", "Colinéarité, déterminant, alignement et coordonnées vectorielles.", "2s_ch3");
        ajouterChapitreStandard(s2s, 4, "Équations de droites et systèmes", "Géométrie & Algèbre", "Vecteur directeur, pente et intersection de droites.", "2s_ch4");
        ajouterChapitreStandard(s2s, 5, "Statistiques descriptives et fluctuations", "Statistiques", "Moyenne, écart-type, médiane et échantillonnage.", "2s_ch5");
        classes.add(s2s);

        // --- Seconde L ---
        ClasseScolaire s2l = new ClasseScolaire("2nde-l", "Seconde L", "lycee", "Littéraire", "Mathématiques appliquées, statistiques, pourcentages et raisonnement logique.");
        ajouterChapitreStandard(s2l, 1, "Nombres, proportions et pourcentages", "Calculs & Données", "Évolutions successives, taux réciproques et indices.", "2l_ch1");
        ajouterChapitreStandard(s2l, 2, "Fonctions usuelles et lectures graphiques", "Analyse", "Fonctions affines, lecture d'images et résolution graphique.", "2l_ch2");
        ajouterChapitreStandard(s2l, 3, "Statistiques et traitement de l'information", "Statistiques", "Diagrammes, moyennes, quartiles et interprétations concrètes.", "2l_ch3");
        ajouterChapitreStandard(s2l, 4, "Introduction aux probabilités", "Probabilités", "Fréquences, événements contraires et équiprobabilité.", "2l_ch4");
        classes.add(s2l);

        // --- Première S1 ---
        ClasseScolaire p1s1 = new ClasseScolaire("1ere-s1", "Première S1", "lycee", "Scientifique 1 (Excellence)", "Programme approfondi de mathématiques pures et démonstrations formelles.");
        ajouterChapitreStandard(p1s1, 1, "Trinôme du second degré et équations", "Algèbre", "Forme canonique, discriminant, factorisation et signes.", "1s1_ch1");
        ajouterChapitreStandard(p1s1, 2, "Dérivation locale et globale", "Analyse", "Nombre dérivé, tangente, fonction dérivée et extremums.", "1s1_ch2");
        ajouterChapitreStandard(p1s1, 3, "Suites numériques et récurrence", "Analyse", "Suites arithmétiques, géométriques, monotonie et limites intuitives.", "1s1_ch3");
        ajouterChapitreStandard(p1s1, 4, "Trigonométrie et cercle trigonométrique", "Analyse", "Radians, formules d'addition et équations trigonométriques.", "1s1_ch4");
        ajouterChapitreStandard(p1s1, 5, "Produit scalaire dans le plan", "Géométrie", "Formules de calcul, orthogonalité, projection et théorème d'Al-Kashi.", "1s1_ch5");
        ajouterChapitreStandard(p1s1, 6, "Probabilités conditionnelles et indépendance", "Probabilités", "Formule des probabilités totales et arbres pondérés.", "1s1_ch6");
        classes.add(p1s1);

        // --- Première S2 ---
        ClasseScolaire p1s2 = new ClasseScolaire("1ere-s2", "Première S2", "lycee", "Scientifique 2 (Sciences Appliquées)", "Mathématiques orientées sciences expérimentales et modélisation.");
        ajouterChapitreStandard(p1s2, 1, "Second degré et étude de signe", "Algèbre", "Résolutions d'équations, inéquations et applications physiques.", "1s2_ch1");
        ajouterChapitreStandard(p1s2, 2, "Dérivation et variations de fonctions", "Analyse", "Calcul de dérivées usuelles et lien avec le sens de variation.", "1s2_ch2");
        ajouterChapitreStandard(p1s2, 3, "Suites arithmético-géométriques", "Analyse", "Modélisation de phénomènes d'évolution et algorithmes.", "1s2_ch3");
        ajouterChapitreStandard(p1s2, 4, "Géométrie vectorielle et produit scalaire", "Géométrie", "Travail d'une force, orthogonalité et calculs d'angles.", "1s2_ch4");
        ajouterChapitreStandard(p1s2, 5, "Variables aléatoires et loi binomiale", "Probabilités", "Schéma de Bernoulli, coefficients binomiaux et espérance.", "1s2_ch5");
        classes.add(p1s2);

        // --- Première L ---
        ClasseScolaire p1l = new ClasseScolaire("1ere-l", "Première L", "lycee", "Littéraire & Sciences Humaines", "Mathématiques pour l'analyse économique, sociale et logique.");
        ajouterChapitreStandard(p1l, 1, "Pourcentages et évolutions temporelles", "Maths Appliquées", "Taux d'évolution, coefficients multiplicateurs et indices de base 100.", "1l_ch1");
        ajouterChapitreStandard(p1l, 2, "Suites arithmétiques et modélisation simple", "Analyse", "Évolutions constantes, représentations et prévisions à terme.", "1l_ch2");
        ajouterChapitreStandard(p1l, 3, "Fonctions du second degré appliquées", "Analyse", "Optimisation de bénéfices, coûts et lectures graphiques.", "1l_ch3");
        ajouterChapitreStandard(p1l, 4, "Statistiques à deux variables", "Statistiques", "Nuage de points, point moyen et droite d'ajustement affine.", "1l_ch4");
        classes.add(p1l);

        // --- Terminale S1 ---
        ClasseScolaire ts1 = new ClasseScolaire("term-s1", "Terminale S1", "lycee", "Scientifique 1 (Excellence Bac)", "Préparation au Baccalauréat Scientifique d'excellence et CPGE.");
        ajouterChapitreStandard(ts1, 1, "Limites de suites et de fonctions", "Analyse", "Théorèmes de comparaison, encadrement et formes indéterminées.", "ts1_ch1");
        ajouterChapitreStandard(ts1, 2, "Continuité et Théorème des Valeurs Intermédiaires", "Analyse", "Corollaire de la bijection, unicité de racine et algorithmes de dichotomie.", "ts1_ch2");
        ajouterChapitreStandard(ts1, 3, "Fonction Exponentielle et Logarithme Népérien", "Analyse", "Propriétés algébriques, dérivées, limites et croissances comparées.", "ts1_ch3");
        ajouterChapitreStandard(ts1, 4, "Calcul Intégral et Primitives", "Analyse", "Intégration par parties, calcul d'aires et valeur moyenne.", "ts1_ch4");
        ajouterChapitreStandard(ts1, 5, "Géométrie dans l'espace", "Géométrie", "Produit scalaire 3D, équation cartésienne de plan et représentations paramétriques.", "ts1_ch5");
        ajouterChapitreStandard(ts1, 6, "Loi Binomiale et Loi Normale", "Probabilités", "Schéma de Bernoulli, approximation et intervalles de fluctuation.", "ts1_ch6");
        classes.add(ts1);

        // --- Terminale S2 ---
        ClasseScolaire ts2 = new ClasseScolaire("term-s2", "Terminale S2", "lycee", "Scientifique 2 (Bac)", "Programme du Baccalauréat Scientifique avec applications concrètes.");
        ajouterChapitreStandard(ts2, 1, "Limites et Continuité de fonctions", "Analyse", "Comportement asymptotique et utilisation du TVI.", "ts2_ch1");
        ajouterChapitreStandard(ts2, 2, "Fonctions Exponentielles et Logarithmes", "Analyse", "Équations différentielles simples et modèles d'évolution.", "ts2_ch2");
        ajouterChapitreStandard(ts2, 3, "Primitives et Intégrales", "Analyse", "Recherche de primitives et calcul d'aires sous la courbe.", "ts2_ch3");
        ajouterChapitreStandard(ts2, 4, "Vecteurs, droites et plans de l'espace", "Géométrie", "Repérage dans l'espace, orthogonalité et équations de plans.", "ts2_ch4");
        ajouterChapitreStandard(ts2, 5, "Probabilités et Lois Continues", "Probabilités", "Loi uniforme, loi exponentielle et loi binomiale.", "ts2_ch5");
        classes.add(ts2);

        // --- Terminale L ---
        ClasseScolaire tl = new ClasseScolaire("term-l", "Terminale L", "lycee", "Littéraire (Bac)", "Mathématiques citoyennes, modèles exponentiels et probabilités.");
        ajouterChapitreStandard(tl, 1, "Croissances exponentielles et logarithmiques", "Analyse", "Fonction logarithme décimal, échelles et modèles de croissance.", "tl_ch1");
        ajouterChapitreStandard(tl, 2, "Suites géométriques et capitalisation", "Maths Financières", "Intérêts simples, composés et remboursements d'emprunts.", "tl_ch2");
        ajouterChapitreStandard(tl, 3, "Probabilités conditionnelles et arbres", "Probabilités", "Calculs d'arbres, tirages et prise de décision.", "tl_ch3");
        ajouterChapitreStandard(tl, 4, "Statistiques à deux variables et corrélations", "Statistiques", "Ajustements linéaires, corrélation et prédictions.", "tl_ch4");
        classes.add(tl);
    }

    private void ajouterChapitreStandard(ClasseScolaire classe, int numero, String titre, String theme, String description, String codePrefix) {
        Chapitre ch = new Chapitre(codePrefix, numero, titre, theme, description);

        // 1. Cours complet
        ch.ajouterRessource(new RessourcePedagogique(
                codePrefix + "_cours",
                "Cours complet - " + titre,
                TypeRessource.COURS_COMPLET,
                "Polycopié complet du cours avec définitions, théorèmes et exemples rédigés.",
                "/documents/cours/" + codePrefix + "_cours.pdf",
                "PDF"
        ));

        // 2. Fiche d'exercices
        ch.ajouterRessource(new RessourcePedagogique(
                codePrefix + "_exo",
                "Fiche d'exercices - " + titre,
                TypeRessource.FICHE_EXERCICES,
                "Série d'exercices progressifs (Niveau 1 : Échauffement, Niveau 2 : Entraînement, Niveau 3 : Approfondissement).",
                "/documents/exercices/" + codePrefix + "_exercices.pdf",
                "PDF"
        ));

        // 3. Corrigé
        ch.ajouterRessource(new RessourcePedagogique(
                codePrefix + "_corrige",
                "Corrigé détaillé - " + titre,
                TypeRessource.CORRIGE,
                "Solutions entièrement rédigées avec barème, conseils méthodologiques et pièges à éviter.",
                "/documents/exercices/" + codePrefix + "_corrige.pdf",
                "PDF"
        ));

        classe.ajouterChapitre(ch);
    }
}
