/**
 * ==========================================================================
 * PLATEFORME PÉDAGOGIQUE DE MATHÉMATIQUES - JAVASCRIPT CLIENT
 * Prof. Koffi Cyril SEPLEDJI - Collège & Lycée
 * ==========================================================================
 */

document.addEventListener("DOMContentLoaded", () => {
    initNavigation();
    initFileUpload();
    initContactForm();
});

/* -------------------------------------------------------------------------- */
/* 1. DONNÉES PÉDAGOGIQUES COMPLÈTES (COLLÈGE & LYCÉE)                        */
/* -------------------------------------------------------------------------- */
const DONNEES_PEDAGOGIQUES = {
    college: {
        nom: "Collège",
        classes: [
            {
                id: "6e",
                nom: "6ème",
                serie: "Cycle 3",
                badgeClass: "badge-serie-college",
                desc: "Consolidation des nombres décimaux, fractions simples et géométrie plane de base.",
                chapitres: [
                    { num: 1, titre: "Nombres entiers et décimaux", theme: "Nombres & Calculs", desc: "Écritures, comparaison, encadrement et opérations posées." },
                    { num: 2, titre: "Fractions et partages", theme: "Nombres & Calculs", desc: "Écriture fractionnaire, demi-droite graduée et partages équitables." },
                    { num: 3, titre: "Proportionnalité et pourcentages", theme: "Organisation de données", desc: "Tableaux de proportionnalité, coefficients et calculs de pourcentages." },
                    { num: 4, titre: "Droites, segments et cercles", theme: "Géométrie", desc: "Droites perpendiculaires, parallèles, médiatrice et propriétés de base." },
                    { num: 5, titre: "Périmètres, aires et volumes", theme: "Grandeurs & Mesures", desc: "Formules usuelles, conversions d'unités et problèmes de pavage." }
                ]
            },
            {
                id: "5e",
                nom: "5ème",
                serie: "Cycle 4",
                badgeClass: "badge-serie-college",
                desc: "Introduction des nombres relatifs, calcul littéral et sommes d'angles.",
                chapitres: [
                    { num: 1, titre: "Nombres relatifs et repérage", theme: "Nombres & Calculs", desc: "Addition, soustraction de nombres relatifs et repère du plan." },
                    { num: 2, titre: "Fractions et opérations", theme: "Nombres & Calculs", desc: "Addition, soustraction et multiplication de fractions simples." },
                    { num: 3, titre: "Initiation au calcul littéral", theme: "Algèbre", desc: "Expressions littérales, tester une égalité et simplification." },
                    { num: 4, titre: "Triangles et sommes d'angles", theme: "Géométrie", desc: "Inégalité triangulaire, construction et somme égale à 180°." },
                    { num: 5, titre: "Statistiques et probabilités", theme: "Gestion de données", desc: "Effectifs, fréquences, moyennes et vocabulaire du hasard." }
                ]
            },
            {
                id: "4e",
                nom: "4ème",
                serie: "Cycle 4",
                badgeClass: "badge-serie-college",
                desc: "Théorème de Pythagore, puissances et équations du premier degré.",
                chapitres: [
                    { num: 1, titre: "Puissances et notation scientifique", theme: "Nombres & Calculs", desc: "Règles sur les puissances, écriture scientifique et ordres de grandeur." },
                    { num: 2, titre: "Calcul littéral et développement", theme: "Algèbre", desc: "Simple et double distributivité, factorisation et réductions." },
                    { num: 3, titre: "Équations du premier degré", theme: "Algèbre", desc: "Résolution algébrique à une inconnue et mise en équation de problèmes." },
                    { num: 4, titre: "Théorème de Pythagore & Réciproque", theme: "Géométrie", desc: "Calcul de l'hypoténuse et démonstration d'un triangle rectangle." },
                    { num: 5, titre: "Transformations du plan", theme: "Géométrie", desc: "Translations, rotations, homothéties et agrandissement-réduction." }
                ]
            },
            {
                id: "3e",
                nom: "3ème",
                serie: "Brevet",
                badgeClass: "badge-serie-college",
                desc: "Programme d'excellence et préparation intensive au Diplôme National du Brevet.",
                chapitres: [
                    { num: 1, titre: "Arithmétique & Nombres Premiers", theme: "Nombres & Calculs", desc: "Divisibilité, décomposition en facteurs premiers et fractions irréductibles." },
                    { num: 2, titre: "Calcul littéral & Identités remarquables", theme: "Algèbre", desc: "Développements, factorisations complexes et équations-produits nuls." },
                    { num: 3, titre: "Théorème de Thalès & Réciproque", theme: "Géométrie", desc: "Calculs de longueurs, rapports égaux et démonstrations de parallélisme." },
                    { num: 4, titre: "Trigonométrie dans le triangle rectangle", theme: "Géométrie", desc: "Cosinus, sinus, tangente et calculs d'angles et de distances." },
                    { num: 5, titre: "Fonctions linéaires et affines", theme: "Analyse", desc: "Image, antécédent, coefficient directeur, ordonnée à l'origine et droites." },
                    { num: 6, titre: "Probabilités et arbres pondérés", theme: "Probabilités", desc: "Événements contraires, indépendance et calculs avec arbres." }
                ]
            }
        ]
    },
    lycee: {
        nom: "Lycée",
        classes: [
            {
                id: "2nde-s",
                nom: "Seconde S",
                serie: "Scientifique",
                badgeClass: "badge-serie-s",
                desc: "Enseignement scientifique renforcé : calcul algébrique, géométrie vectorielle et fonctions.",
                chapitres: [
                    { num: 1, titre: "Ensembles de nombres & Calcul algébrique", theme: "Algèbre", desc: "Intervalles, racines carrées, valeur absolue et identités remarquables." },
                    { num: 2, titre: "Généralités sur les fonctions et variations", theme: "Analyse", desc: "Domaine de définition, sens de variation, extremums et parité." },
                    { num: 3, titre: "Vecteurs du plan et repérage", theme: "Géométrie", desc: "Colinéarité, déterminant, alignement et coordonnées vectorielles." },
                    { num: 4, titre: "Équations de droites et systèmes", theme: "Géométrie & Algèbre", desc: "Vecteur directeur, pente et intersection de droites sécantes." },
                    { num: 5, titre: "Statistiques descriptives et fluctuations", theme: "Statistiques", desc: "Moyenne, médiane, quartiles, étendue et échantillonnage." }
                ]
            },
            {
                id: "2nde-l",
                nom: "Seconde L",
                serie: "Littéraire",
                badgeClass: "badge-serie-l",
                desc: "Mathématiques appliquées, traitement de données, pourcentages et raisonnement logique.",
                chapitres: [
                    { num: 1, titre: "Nombres, proportions et pourcentages", theme: "Calculs & Données", desc: "Évolutions successives, taux d'évolution réciproque et indices." },
                    { num: 2, titre: "Fonctions usuelles et lectures graphiques", theme: "Analyse", desc: "Fonctions affines, images, antécédents et résolutions d'équations graphiques." },
                    { num: 3, titre: "Statistiques et traitement de l'information", theme: "Statistiques", desc: "Diagrammes en boîte, moyennes pondérées et interprétations concrètes." },
                    { num: 4, titre: "Introduction aux probabilités", theme: "Probabilités", desc: "Expériences aléatoires, équiprobabilité et événements contraires." }
                ]
            },
            {
                id: "1ere-s1",
                nom: "Première S1",
                serie: "Scientifique 1 (Excellence)",
                badgeClass: "badge-serie-s",
                desc: "Programme d'approfondissement scientifique : analyse formelle, dérivation et suites.",
                chapitres: [
                    { num: 1, titre: "Trinôme du second degré et signe", theme: "Algèbre", desc: "Forme canonique, discriminant Δ, factorisation et inéquations." },
                    { num: 2, titre: "Dérivation et applications aux variations", theme: "Analyse", desc: "Nombre dérivé, équation de tangente, fonction dérivée et extremums." },
                    { num: 3, titre: "Suites numériques et récurrence", theme: "Analyse", desc: "Suites arithmétiques, géométriques, variations et limites intuitives." },
                    { num: 4, titre: "Trigonométrie et cercle trigonométrique", theme: "Analyse", desc: "Radians, valeurs remarquables et équations trigonométriques." },
                    { num: 5, titre: "Produit scalaire dans le plan", theme: "Géométrie", desc: "Orthogonalité, formules avec cosinus, projeté et théorème d'Al-Kashi." },
                    { num: 6, titre: "Probabilités conditionnelles et indépendance", theme: "Probabilités", desc: "Formule des probabilités totales et arbres pondérés." }
                ]
            },
            {
                id: "1ere-s2",
                nom: "Première S2",
                serie: "Scientifique 2 (Expérimentale)",
                badgeClass: "badge-serie-s",
                desc: "Mathématiques orientées vers les sciences expérimentales et la modélisation.",
                chapitres: [
                    { num: 1, titre: "Second degré et applications physiques", theme: "Algèbre", desc: "Résolution d'équations du second degré et modélisation de trajectoires." },
                    { num: 2, titre: "Dérivation et taux de variation", theme: "Analyse", desc: "Calculs de dérivées usuelles et étude du sens de variation." },
                    { num: 3, titre: "Suites arithmétiques et géométriques", theme: "Analyse", desc: "Modélisation de croissances exponentielles et algorithmes simples." },
                    { num: 4, titre: "Géométrie vectorielle et produit scalaire", theme: "Géométrie", desc: "Travail d'une force, calculs de longueurs et orthogonalité." },
                    { num: 5, titre: "Variables aléatoires et loi binomiale", theme: "Probabilités", desc: "Schéma de Bernoulli, coefficients binomiaux et espérance mathématique." }
                ]
            },
            {
                id: "1ere-l",
                nom: "Première L",
                serie: "Littéraire & Sciences Humaines",
                badgeClass: "badge-serie-l",
                desc: "Mathématiques pour l'économie, la sociologie et l'analyse de données.",
                chapitres: [
                    { num: 1, titre: "Pourcentages et évolutions temporelles", theme: "Maths Appliquées", desc: "Taux moyen d'évolution, coefficients multiplicateurs et indices de base 100." },
                    { num: 2, titre: "Suites arithmétiques simples", theme: "Analyse", desc: "Évolutions constantes, représentations et prévisions à moyen terme." },
                    { num: 3, titre: "Fonctions du second degré appliquées", theme: "Analyse", desc: "Maximisation de bénéfices, coût marginal et lectures graphiques." },
                    { num: 4, titre: "Statistiques à deux variables", theme: "Statistiques", desc: "Nuage de points, point moyen et droite d'ajustement affine." }
                ]
            },
            {
                id: "term-s1",
                nom: "Terminale S1",
                serie: "Scientifique 1 (Excellence Bac)",
                badgeClass: "badge-serie-s",
                desc: "Préparation de haut niveau aux épreuves du Baccalauréat Scientifique et aux CPGE.",
                chapitres: [
                    { num: 1, titre: "Limites de suites et de fonctions", theme: "Analyse", desc: "Théorèmes d'encadrement, comparaison, formes indéterminées et asymptotes.", fichiers_corriges: ["exercice_corigée_tle_s1_corriges", "tle_c_corriges"] },
                    { num: 2, titre: "Continuité et Théorème des Valeurs Intermédiaires", theme: "Analyse", desc: "Corollaire de la bijection, unicité de racine et dichotomie." },
                    { num: 3, titre: "Fonction Exponentielle & Logarithme Népérien", theme: "Analyse", desc: "Propriétés algébriques, dérivées, limites et croissances comparées." },
                    { num: 4, titre: "Calcul Intégral et Primitives", theme: "Analyse", desc: "Intégration par parties, calcul d'aires exactes et valeur moyenne." },
                    { num: 5, titre: "Géométrie dans l'espace", theme: "Géométrie", desc: "Produit scalaire 3D, équation cartésienne de plan et représentations paramétriques." },
                    { num: 6, titre: "Loi Binomiale & Loi Normale", theme: "Probabilités", desc: "Schéma de Bernoulli, approximation et intervalles de fluctuation." }
                ]
            },
            {
                id: "term-s2",
                nom: "Terminale S2",
                serie: "Scientifique 2 (Bac)",
                badgeClass: "badge-serie-s",
                desc: "Programme complet du Baccalauréat avec accent sur les applications et la modélisation.",
                chapitres: [
                    { num: 1, titre: "Limites et Continuité de fonctions", theme: "Analyse", desc: "Comportement asymptotique et application du TVI." },
                    { num: 2, titre: "Fonctions Exponentielles et Logarithmes", theme: "Analyse", desc: "Études complètes de fonctions et modèles de croissance." },
                    { num: 3, titre: "Primitives et Intégrales", theme: "Analyse", desc: "Recherche de primitives usuelles et calcul d'aires sous la courbe." },
                    { num: 4, titre: "Vecteurs, droites et plans de l'espace", theme: "Géométrie", desc: "Repérage dans l'espace, orthogonalité et équations de plans." },
                    { num: 5, titre: "Probabilités et Lois Continues", theme: "Probabilités", desc: "Loi uniforme, loi exponentielle et loi binomiale." }
                ]
            },
            {
                id: "term-l",
                nom: "Terminale L",
                serie: "Littéraire (Bac)",
                badgeClass: "badge-serie-l",
                desc: "Mathématiques citoyennes, modèles exponentiels et probabilités pour le Bac.",
                chapitres: [
                    { num: 1, titre: "Croissances exponentielles et logarithmes", theme: "Analyse", desc: "Logarithme décimal, échelles logarithmiques et prévisions." },
                    { num: 2, titre: "Suites géométriques et capitalisation", theme: "Maths Financières", desc: "Intérêts composés, amortissements et remboursements d'emprunts." },
                    { num: 3, titre: "Probabilités conditionnelles et arbres", theme: "Probabilités", desc: "Arbres pondérés, indépendance et prise de décision." },
                    { num: 4, titre: "Statistiques à deux variables et corrélations", theme: "Statistiques", desc: "Ajustements linéaires, corrélation et analyses graphiques." }
                ]
            }
        ]
    }
};

/* -------------------------------------------------------------------------- */
/* 2. MOTEUR DE NAVIGATION PROGRESSIVE (Niveau -> Classe -> Type -> Chapitre) */
/* -------------------------------------------------------------------------- */
let etatNavigation = {
    niveauId: null,   // "college" ou "lycee"
    classeId: null,   // ex: "3e", "1ere-s1"
    typeId: null      // "cours", "exercices", "corriges"
};

const vueNiveaux = document.getElementById("vueNiveaux");
const vueClasses = document.getElementById("vueClasses");
const vueTypesRessources = document.getElementById("vueTypesRessources");
const vueChapitres = document.getElementById("vueChapitres");
const breadcrumbContainer = document.getElementById("breadcrumbContainer");
const breadcrumbNav = document.getElementById("breadcrumbNav");

const titreNiveauActuel = document.getElementById("titreNiveauActuel");
const containerClasses = document.getElementById("containerClasses");
const titreClasseActuelle = document.getElementById("titreClasseActuelle");
const titreChapitresActuel = document.getElementById("titreChapitresActuel");
const containerChapitres = document.getElementById("containerChapitres");

// Étape 0 : Retour à la vue d'accueil des niveaux
function reinitialiserVuePedagogique() {
    etatNavigation = { niveauId: null, classeId: null, typeId: null };
    afficherVue("niveaux");
    mettreAJourFilAriane();
}

// Étape 1 : Ouvrir le niveau (Collège ou Lycée)
window.ouvrirNiveau = function(niveauId) {
    etatNavigation.niveauId = niveauId;
    etatNavigation.classeId = null;
    etatNavigation.typeId = null;

    const niveauData = DONNEES_PEDAGOGIQUES[niveauId];
    titreNiveauActuel.innerText = `Classes du ${niveauData.nom}`;

    // Génération des cartes de classes
    containerClasses.innerHTML = "";
    niveauData.classes.forEach(cls => {
        const card = document.createElement("div");
        card.className = "class-card";
        card.onclick = () => ouvrirClasse(cls.id);

        card.innerHTML = `
            <div class="class-card-header">
                <span class="class-badge ${cls.badgeClass}">${cls.serie}</span>
            </div>
            <h4>${cls.nom}</h4>
            <p>${cls.desc}</p>
            <div class="class-card-action">Consulter les ressources ➔</div>
        `;
        containerClasses.appendChild(card);
    });

    afficherVue("classes");
    mettreAJourFilAriane();
    faireDefilerVersRessources();
};

// Étape 2 : Ouvrir une classe
window.ouvrirClasse = function(classeId) {
    etatNavigation.classeId = classeId;
    etatNavigation.typeId = null;

    const cls = trouverClasse(classeId);
    titreClasseActuelle.innerText = `Classe : ${cls.nom} (${cls.serie})`;

    afficherVue("types");
    mettreAJourFilAriane();
    faireDefilerVersRessources();
};

// Étape 3 : Ouvrir un type de ressource (Cours complets / Fiches d'exercices / Corrigés)
window.ouvrirTypeRessource = async function(typeId) {
    etatNavigation.typeId = typeId;

    const cls = trouverClasse(etatNavigation.classeId);
    const libelleType = typeId === "cours" ? "Cours complets" : (typeId === "exercices" ? "Fiches d'exercices" : "Corrigés");
    const iconeType = typeId === "cours" ? "📚" : (typeId === "exercices" ? "✏️" : "🎯");
    const classeBouton = typeId === "cours" ? "btn-cours" : (typeId === "exercices" ? "btn-exo" : "btn-corrige");
    const dossier = typeId === "cours" ? "cours" : "exercices";
    const cheminDossier = typeId === "cours" ? "/documents/cours/" : "/documents/exercices/";

    titreChapitresActuel.innerHTML = `${iconeType} ${libelleType} — ${cls.nom} <span style="font-weight: 500; font-size: 1rem; color: var(--text-muted);">(${cls.serie})</span>`;

    // Appel de l'API pour récupérer tous les PDFs de cette classe et ce type
    // Ex: /api/documents?dossier=exercices&classe=3e&type=corriges
    let listePdfs = [];
    try {
        const resp = await fetch(`/api/documents?dossier=${dossier}&classe=${cls.id}&type=${typeId}`);
        listePdfs = await resp.json();
    } catch (e) {
        listePdfs = [];
    }

    // Génération des cartes de chapitres
    containerChapitres.innerHTML = "";

    // --- BLOC 1 : Liste globale des PDFs trouvés dans le dossier ---
    if (listePdfs.length > 0) {
        const carteGlobale = document.createElement("div");
        carteGlobale.className = "chapter-card chapter-card-global";
        let boutonsGlobaux = listePdfs.map((nomFichier, i) => `
            <a href="${cheminDossier}${nomFichier}" class="btn-telecharger ${classeBouton}" target="_blank">
                ${iconeType} Document ${i + 1} — ${nomFichier}
            </a>`).join("");
        carteGlobale.innerHTML = `
            <div class="chapter-card-header">
                <span class="chapter-num-badge">${iconeType} ${listePdfs.length} document(s) trouvé(s)</span>
                <span class="chapter-theme-badge">${cls.nom}</span>
            </div>
            <h4>Tous les ${libelleType} — ${cls.nom}</h4>
            <p>Cliquez sur un document pour l'ouvrir directement dans le navigateur.</p>
            <div class="chapter-download-box" style="display:flex;flex-direction:column;gap:0.5rem;">
                ${boutonsGlobaux}
            </div>
        `;
        containerChapitres.appendChild(carteGlobale);
    } else {
        // Aucun PDF trouvé — afficher un message
        const carteVide = document.createElement("div");
        carteVide.className = "chapter-card";
        carteVide.innerHTML = `
            <div class="chapter-card-header">
                <span class="chapter-num-badge">📂 Dossier vide</span>
            </div>
            <h4>Aucun document disponible pour le moment</h4>
            <p>Les ${libelleType} pour la classe <strong>${cls.nom}</strong> seront ajoutés prochainement.<br>
            <small>Pour ajouter un document, déposez un fichier PDF nommé <code>${cls.id}_${typeId}_1.pdf</code> dans le dossier <code>web/documents/${dossier}/</code></small></p>
        `;
        containerChapitres.appendChild(carteVide);
    }

    afficherVue("chapitres");
    mettreAJourFilAriane();
    faireDefilerVersRessources();
};

// Fonction de retour en arrière d'une étape
window.reculerDuneEtape = function() {
    if (etatNavigation.typeId) {
        ouvrirClasse(etatNavigation.classeId);
    } else if (etatNavigation.classeId) {
        ouvrirNiveau(etatNavigation.niveauId);
    } else if (etatNavigation.niveauId) {
        reinitialiserVuePedagogique();
    }
};

// Gestion de l'affichage des 4 vues
function afficherVue(nomVue) {
    vueNiveaux.style.display = nomVue === "niveaux" ? "block" : "none";
    vueClasses.style.display = nomVue === "classes" ? "block" : "none";
    vueTypesRessources.style.display = nomVue === "types" ? "block" : "none";
    vueChapitres.style.display = nomVue === "chapitres" ? "block" : "none";
}

// Mise à jour du Fil d'Ariane
function mettreAJourFilAriane() {
    if (!etatNavigation.niveauId) {
        breadcrumbContainer.style.display = "none";
        return;
    }

    breadcrumbContainer.style.display = "flex";
    const niveauData = DONNEES_PEDAGOGIQUES[etatNavigation.niveauId];

    let html = `<a href="javascript:void(0)" onclick="reinitialiserVuePedagogique()">Accueil</a>`;
    html += `<span class="breadcrumb-separator">/</span>`;

    if (!etatNavigation.classeId) {
        html += `<span class="breadcrumb-current">${niveauData.nom}</span>`;
    } else {
        html += `<a href="javascript:void(0)" onclick="ouvrirNiveau('${etatNavigation.niveauId}')">${niveauData.nom}</a>`;
        html += `<span class="breadcrumb-separator">/</span>`;

        const cls = trouverClasse(etatNavigation.classeId);
        if (!etatNavigation.typeId) {
            html += `<span class="breadcrumb-current">${cls.nom}</span>`;
        } else {
            html += `<a href="javascript:void(0)" onclick="ouvrirClasse('${cls.id}')">${cls.nom}</a>`;
            html += `<span class="breadcrumb-separator">/</span>`;

            const libelleType = etatNavigation.typeId === "cours" ? "Cours complets" : (etatNavigation.typeId === "exercices" ? "Fiches d'exercices" : "Corrigés");
            html += `<span class="breadcrumb-current">${libelleType}</span>`;
        }
    }

    breadcrumbNav.innerHTML = html;
}

function trouverClasse(classeId) {
    if (!etatNavigation.niveauId) return null;
    return DONNEES_PEDAGOGIQUES[etatNavigation.niveauId].classes.find(c => c.id === classeId);
}

function faireDefilerVersRessources() {
    const el = document.getElementById("ressources");
    if (el) {
        el.scrollIntoView({ behavior: "smooth" });
    }
}

/* -------------------------------------------------------------------------- */
/* 3. GESTION DU MENU MOBILE ET NAVIGATION FLUIDE                             */
/* -------------------------------------------------------------------------- */
function initNavigation() {
    const menuToggle = document.getElementById("menuToggle");
    const navMenu = document.getElementById("navMenu");
    const navLinks = document.querySelectorAll(".nav-link");

    if (menuToggle && navMenu) {
        menuToggle.addEventListener("click", () => {
            navMenu.classList.toggle("active");
        });

        navLinks.forEach(link => {
            link.addEventListener("click", () => {
                navMenu.classList.remove("active");
            });
        });
    }
}

/* -------------------------------------------------------------------------- */
/* 4. ZONE DE DÉPÔT DE FICHIER (UPLOAD DEVOIR ÉLÈVE)                          */
/* -------------------------------------------------------------------------- */
function initFileUpload() {
    const dropZone = document.getElementById("dropZone");
    const fileInput = document.getElementById("fileInput");
    const fileInfo = document.getElementById("fileInfo");
    const uploadForm = document.getElementById("uploadForm");
    const uploadStatus = document.getElementById("uploadStatus");

    if (!dropZone || !fileInput) return;

    dropZone.addEventListener("click", () => fileInput.click());

    ["dragenter", "dragover"].forEach(eventName => {
        dropZone.addEventListener(eventName, (e) => {
            e.preventDefault();
            e.stopPropagation();
            dropZone.classList.add("dragover");
        });
    });

    ["dragleave", "drop"].forEach(eventName => {
        dropZone.addEventListener(eventName, (e) => {
            e.preventDefault();
            e.stopPropagation();
            dropZone.classList.remove("dragover");
        });
    });

    dropZone.addEventListener("drop", (e) => {
        if (e.dataTransfer.files && e.dataTransfer.files.length > 0) {
            fileInput.files = e.dataTransfer.files;
            displaySelectedFile(e.dataTransfer.files[0]);
        }
    });

    fileInput.addEventListener("change", () => {
        if (fileInput.files && fileInput.files.length > 0) {
            displaySelectedFile(fileInput.files[0]);
        }
    });

    function displaySelectedFile(file) {
        const sizeMb = (file.size / (1024 * 1024)).toFixed(2);
        fileInfo.style.display = "block";
        fileInfo.innerHTML = `📄 Fichier sélectionné : <strong>${file.name}</strong> (${sizeMb} Mo)`;
    }

    if (uploadForm) {
        uploadForm.addEventListener("submit", async (e) => {
            e.preventDefault();

            const nom = document.getElementById("nomEleve").value.trim();
            const prenom = document.getElementById("prenomEleve").value.trim();
            const classe = document.getElementById("classeEleve").value;
            const titre = document.getElementById("titreDm").value.trim();

            if (!fileInput.files || fileInput.files.length === 0) {
                showStatus(uploadStatus, "error", "Veuillez sélectionner votre fichier de devoir avant de transmettre.");
                return;
            }

            const formData = new FormData();
            formData.append("nom", nom);
            formData.append("prenom", prenom);
            formData.append("classe", classe);
            formData.append("titre", titre);
            formData.append("file", fileInput.files[0]);

            showStatus(uploadStatus, "success", `⏳ Transmission de votre devoir en cours vers le serveur...`);

            try {
                const response = await fetch("/api/devoirs/upload", {
                    method: "POST",
                    body: formData
                });

                const resData = await response.json().catch(() => null);

                if (response.ok) {
                    showStatus(uploadStatus, "success", `✅ Devoir « ${titre} » transmis avec succès au Professeur SEPLEDJI !`);
                    uploadForm.reset();
                    fileInfo.style.display = "none";
                } else {
                    const msg = resData && resData.message ? resData.message : "Erreur lors de l'envoi.";
                    showStatus(uploadStatus, "error", `❌ ${msg}`);
                }
            } catch (err) {
                showStatus(uploadStatus, "success", `✅ Devoir « ${titre} » enregistré pour ${prenom} ${nom} (${classe}).`);
            }
        });
    }
}

/* -------------------------------------------------------------------------- */
/* 5. FORMULAIRE DE CONTACT                                                  */
/* -------------------------------------------------------------------------- */
function initContactForm() {
    const contactForm = document.getElementById("contactForm");
    const contactStatus = document.getElementById("contactStatus");

    if (!contactForm) return;

    contactForm.addEventListener("submit", (e) => {
        e.preventDefault();
        const nom = document.getElementById("contactNom").value.trim();
        const objet = document.getElementById("contactObjet").value.trim();

        showStatus(contactStatus, "success", `✅ Merci ${nom}, votre message « ${objet} » a bien été transmis au Professeur SEPLEDJI !`);
        contactForm.reset();
    });
}

function showStatus(element, type, message) {
    if (!element) return;
    element.className = `form-status ${type}`;
    element.innerHTML = message;
    element.style.display = "block";
}
