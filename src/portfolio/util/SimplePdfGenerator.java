package portfolio.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Utilitaire léger en Java pur (sans dépendance externe) pour générer des fichiers PDF valides.
 * Produit des documents PDF A4 standard lisibles par tous les navigateurs et lecteurs PDF.
 */
public class SimplePdfGenerator {

    public static void main(String[] args) {
        try {
            System.out.println("Génération des premiers documents PDF pédagogiques...");

            // 1. Création des dossiers cibles s'ils n'existent pas
            Path cvDir = Paths.get("web/documents/cv");
            Path coursDir = Paths.get("web/documents/cours");
            Path exoDir = Paths.get("web/documents/exercices");

            Files.createDirectories(cvDir);
            Files.createDirectories(coursDir);
            Files.createDirectories(exoDir);

            // 2. Génération du CV de l'Enseignant
            genererPdf(
                cvDir.resolve("CV_Prof_SEPLEDJI.pdf"),
                "CURRICULUM VITAE - PROF. KOFFI CYRIL SEPLEDJI",
                "Enseignant de Mathématiques | Master Cryptographie & Sécurité",
                List.of(
                    "COORDONNEES :",
                    "- Email : Kofficyrilsepledji01@gmail.com",
                    "- Telephone / WhatsApp : +221 78 835 45 71",
                    "",
                    "FORMATION ACADEMIQUE :",
                    "- Master Transmission de Donnees & Securite (Option Cryptographie) - Dakar, Senegal",
                    "- Licence en Mathematiques & Informatique Fondamentale",
                    "- Baccalaureat Scientifique (Serie C / S)",
                    "",
                    "EXPERIENCE PEDAGOGIQUE :",
                    "- Enseignant de Mathematiques en College & Lycee (6e a Terminale)",
                    "- Preparation intensive aux examens d'Etat : Brevet (DNB) & Baccalaureat",
                    "- Cours particuliers a domicile et en ligne (Accompagnement personnalise)",
                    "",
                    "DOMAINES D'EXPERTISE :",
                    "- Algebre, Analyse, Geometrie plane et dans l'espace, Probabilites",
                    "- Cryptographie theorique et appliquee, Securite des reseaux",
                    "- Pedaogie par objectifs et methodologie de demonstration"
                )
            );

            // 3. Génération de Cours Exemples
            genererPdf(
                coursDir.resolve("thales_cours.pdf"),
                "COURS DE MATHEMATIQUES - 3EME",
                "Chapitre : Theoreme de Thales et Reciproque",
                List.of(
                    "I. ENONCE DU THEOREME DE THALES :",
                    "Soient deux droites (d) et (d') secantes en un point A.",
                    "Soient B et M deux points de (d) distincts de A.",
                    "Soient C et N deux points de (d') distincts de A.",
                    "Si les droites (BC) et (MN) sont paralleles, alors on a l'egalite des rapports :",
                    "      AM / AB = AN / AC = MN / BC",
                    "",
                    "II. APPLICATION AU CALCUL DE LONGUEURS :",
                    "Le theoreme permet de calculer une longueur inconnue connaissant 3 autres longueurs.",
                    "",
                    "III. RECIPROQUE DU THEOREME DE THALES :",
                    "Si les points A, M, B d'une part, et A, N, C d'autre part, sont alignes dans le meme ordre,",
                    "et si AM / AB = AN / AC, alors les droites (MN) et (BC) sont paralleles.",
                    "",
                    "CONSEIL METHODOLOGIQUE DU PROF. SEPLEDJI :",
                    "Toujours bien rediger les hypotheses : 'On sait que...', 'Or d'apres...', 'Donc...'."
                )
            );

            genererPdf(
                coursDir.resolve("derivation_cours.pdf"),
                "COURS DE MATHEMATIQUES - PREMIERE S1 / S2",
                "Chapitre : Derivation & Applications aux Variations",
                List.of(
                    "I. NOMBRE DERIVE ET TANGENTE :",
                    "Soit f une fonction definie sur un intervalle I et a un point de I.",
                    "Le nombre derive de f en a, note f'(a), est la limite quand h tend vers 0 de :",
                    "      lim [ f(a + h) - f(a) ] / h",
                    "L'equation de la tangente au point d'abscisse a est donnee par :",
                    "      y = f'(a)(x - a) + f(a)",
                    "",
                    "II. DERIVEES DES FONCTIONS USUELLES :",
                    "- (x^n)' = n * x^(n-1)",
                    "- (1/x)' = -1 / x^2",
                    "- (sqrt(x))' = 1 / (2 * sqrt(x))",
                    "",
                    "III. LIEN DERIVEE ET SENS DE VARIATION :",
                    "- Si f'(x) > 0 sur I, alors f est strictement croissante sur I.",
                    "- Si f'(x) < 0 sur I, alors f est strictement decroissante sur I.",
                    "- Si f'(x) = 0 et change de signe en a, alors f admet un extremum local en a."
                )
            );

            // 4. Génération de Fiches d'exercices & Corrigés
            genererPdf(
                exoDir.resolve("thales_exercices.pdf"),
                "FICHE D'EXERCICES - CLASSE DE 3EME",
                "Feuille de TD : Applications du Theoreme de Thales",
                List.of(
                    "EXERCICE 1 (Echauffement - Calcul direct) :",
                    "Sur une figure, on a (AB) // (CD). OA = 3 cm, OB = 4 cm, OC = 6 cm.",
                    "Calculer la longueur OD.",
                    "",
                    "EXERCICE 2 (Demonstration de parallelisme) :",
                    "Soit un triangle ABC tel que AB = 7.5 cm, AC = 6 cm.",
                    "Soit M sur [AB] avec AM = 2.5 cm et N sur [AC] avec AN = 2 cm.",
                    "Demontrer que les droites (MN) et (BC) sont paralleles.",
                    "",
                    "EXERCICE 3 (Probleme concret Brevet) :",
                    "Un geometre souhaite mesurer la hauteur d'un batiment a l'aide d'un baton vertical.",
                    "En utilisant les ombres portees et le theoreme de Thales, calculer la hauteur exacte."
                )
            );

            genererPdf(
                exoDir.resolve("thales_corrige.pdf"),
                "CORRIGE DETAILLE - CLASSE DE 3EME",
                "Solutions types : Theoreme de Thales",
                List.of(
                    "SOLUTION EXERCICE 1 :",
                    "Les droites (AD) et (BC) sont secantes en O et (AB) // (CD).",
                    "D'apres le theoreme de Thales : OA/OD = OB/OC => OD = (OA * OC) / OB = (3 * 6) / 4 = 4.5 cm.",
                    "",
                    "SOLUTION EXERCICE 2 :",
                    "1. On calcule les rapports separement :",
                    "   AM / AB = 2.5 / 7.5 = 1/3",
                    "   AN / AC = 2 / 6 = 1/3",
                    "2. On constate que AM/AB = AN/AC.",
                    "3. Les points A, M, B et A, N, C etant alignes dans le meme ordre,",
                    "   d'apres la reciproque du theoreme de Thales, les droites (MN) et (BC) sont paralleles."
                )
            );

            System.out.println("Tous les fichiers PDF ont ete generes avec succes dans web/documents/ !");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Génère un fichier PDF A4 valide standard (PDF 1.4).
     */
    public static void genererPdf(Path destination, String titre, String sousTitre, List<String> lignes) throws IOException {
        ByteArrayOutputStream streamContent = new ByteArrayOutputStream();
        
        // Commandes de dessin PDF (flux de texte)
        StringBuilder sb = new StringBuilder();
        sb.append("BT\n");
        
        // En-tête bleu institutionnel
        sb.append("/F1 16 Tf\n");
        sb.append("0.08 0.23 0.54 rg\n"); // Couleur bleu
        sb.append("50 780 Td\n");
        sb.append("(").append(echapperPdf(titre)).append(") Tj\n");

        // Sous-titre
        sb.append("0 -24 Td\n");
        sb.append("/F1 12 Tf\n");
        sb.append("0.2 0.3 0.4 rg\n");
        sb.append("(").append(echapperPdf(sousTitre)).append(") Tj\n");

        // Ligne de séparation visuelle
        sb.append("0 -15 Td\n");
        sb.append("/F1 9 Tf\n");
        sb.append("0.5 0.5 0.5 rg\n");
        sb.append("(---------------------------------------------------------------------------------------------------------) Tj\n");

        // Corps du document
        sb.append("0 -22 Td\n");
        sb.append("/F1 10 Tf\n");
        sb.append("0.1 0.15 0.2 rg\n");

        for (String ligne : lignes) {
            if (ligne.isEmpty()) {
                sb.append("0 -14 Td\n");
            } else if (ligne.startsWith("I.") || ligne.startsWith("II.") || ligne.startsWith("III.") || ligne.startsWith("FORMATION") || ligne.startsWith("EXPERIENCE") || ligne.startsWith("COORDONNEES") || ligne.startsWith("DOMAINES") || ligne.startsWith("EXERCICE") || ligne.startsWith("SOLUTION")) {
                sb.append("0 -16 Td\n");
                sb.append("/F1 11 Tf\n");
                sb.append("0.08 0.23 0.54 rg\n");
                sb.append("(").append(echapperPdf(ligne)).append(") Tj\n");
                sb.append("/F1 10 Tf\n");
                sb.append("0.1 0.15 0.2 rg\n");
            } else {
                sb.append("0 -13 Td\n");
                sb.append("(").append(echapperPdf(ligne)).append(") Tj\n");
            }
        }

        // Pied de page
        sb.append("0 -35 Td\n");
        sb.append("/F1 8 Tf\n");
        sb.append("0.6 0.6 0.6 rg\n");
        sb.append("(Espace Pedagogique - Prof. Koffi Cyril SEPLEDJI | Document officiel) Tj\n");
        sb.append("ET\n");

        byte[] streamBytes = sb.toString().getBytes(StandardCharsets.ISO_8859_1);

        // Construction du conteneur PDF 1.4
        List<Long> offsets = new ArrayList<>();
        ByteArrayOutputStream pdf = new ByteArrayOutputStream();

        pdf.write("%PDF-1.4\n".getBytes(StandardCharsets.ISO_8859_1));

        // Obj 1 : Catalog
        offsets.add((long) pdf.size());
        pdf.write("1 0 obj\n<< /Type /Catalog /Pages 2 0 R >>\nendobj\n".getBytes(StandardCharsets.ISO_8859_1));

        // Obj 2 : Pages
        offsets.add((long) pdf.size());
        pdf.write("2 0 obj\n<< /Type /Pages /Kids [3 0 R] /Count 1 >>\nendobj\n".getBytes(StandardCharsets.ISO_8859_1));

        // Obj 3 : Page (A4 : 595 x 842 points)
        offsets.add((long) pdf.size());
        pdf.write("3 0 obj\n<< /Type /Page /Parent 2 0 R /MediaBox [0 0 595 842] /Contents 4 0 R /Resources << /Font << /F1 5 0 R >> >> >>\nendobj\n".getBytes(StandardCharsets.ISO_8859_1));

        // Obj 4 : Contents stream
        offsets.add((long) pdf.size());
        pdf.write(("4 0 obj\n<< /Length " + streamBytes.length + " >>\nstream\n").getBytes(StandardCharsets.ISO_8859_1));
        pdf.write(streamBytes);
        pdf.write("\nendstream\nendobj\n".getBytes(StandardCharsets.ISO_8859_1));

        // Obj 5 : Font (Helvetica standard)
        offsets.add((long) pdf.size());
        pdf.write("5 0 obj\n<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica >>\nendobj\n".getBytes(StandardCharsets.ISO_8859_1));

        // XRef table
        long xrefOffset = pdf.size();
        pdf.write("xref\n0 6\n0000000000 65535 f \n".getBytes(StandardCharsets.ISO_8859_1));
        for (Long offset : offsets) {
            String entry = String.format("%010d 00000 n \n", offset);
            pdf.write(entry.getBytes(StandardCharsets.ISO_8859_1));
        }

        // Trailer
        pdf.write(("trailer\n<< /Size 6 /Root 1 0 R >>\nstartxref\n" + xrefOffset + "\n%%EOF\n").getBytes(StandardCharsets.ISO_8859_1));

        Files.write(destination, pdf.toByteArray());
    }

    private static String echapperPdf(String s) {
        if (s == null) return "";
        // Remplacement des caractères accentués pour police Helvetica Type1 standard
        s = s.replace("é", "e").replace("è", "e").replace("ê", "e").replace("ë", "e")
             .replace("à", "a").replace("â", "a")
             .replace("î", "i").replace("ï", "i")
             .replace("ô", "o")
             .replace("ù", "u").replace("û", "u")
             .replace("ç", "c")
             .replace("É", "E").replace("È", "E")
             .replace("(", "\\(").replace(")", "\\)");
        return s;
    }
}
