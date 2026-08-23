package portfolio.server;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Set;

/**
 * Gestionnaire HTTP sécurisé pour la réception et le stockage des devoirs des élèves (POST).
 * Implémente la protection anti-Path Traversal et le filtrage strict des extensions.
 */
public class UploadHandler implements HttpHandler {

    private final Path uploadDirectory;
    private static final Set<String> EXTENSIONS_AUTORISEES = Set.of("pdf", "png", "jpg", "jpeg");
    private static final long MAX_FILE_SIZE = 25 * 1024 * 1024; // 25 Mo max

    public UploadHandler(String uploadDir) {
        this.uploadDirectory = Paths.get(uploadDir).toAbsolutePath().normalize();
        try {
            if (!Files.exists(this.uploadDirectory)) {
                Files.createDirectories(this.uploadDirectory);
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de la création du dossier d'upload : " + e.getMessage());
        }
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String method = exchange.getRequestMethod();

        if ("OPTIONS".equalsIgnoreCase(method)) {
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "POST, OPTIONS");
            exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type");
            exchange.sendResponseHeaders(204, -1);
            exchange.close();
            return;
        }

        if (!"POST".equalsIgnoreCase(method)) {
            sendJsonResponse(exchange, 405, false, "405 Method Not Allowed - Seules les requêtes POST sont autorisées.");
            return;
        }

        try {
            // Lecture du corps de la requête
            InputStream is = exchange.getRequestBody();
            ByteArrayOutputStream buffer = new ByteArrayOutputStream();
            byte[] data = new byte[8192];
            int nRead;
            long totalRead = 0;

            while ((nRead = is.read(data, 0, data.length)) != -1) {
                totalRead += nRead;
                if (totalRead > MAX_FILE_SIZE) {
                    sendJsonResponse(exchange, 413, false, "Fichier trop volumineux. La taille maximale est de 25 Mo.");
                    return;
                }
                buffer.write(data, 0, nRead);
            }

            byte[] requestBodyBytes = buffer.toByteArray();
            String contentType = exchange.getRequestHeaders().getFirst("Content-Type");

            // Traitement et sauvegarde du fichier
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String safeFileName = "devoir_" + timestamp + ".bin";

            // Si c'est un multipart/form-data, tentative d'extraction basique
            if (contentType != null && contentType.toLowerCase().contains("multipart/form-data")) {
                safeFileName = extraireEtSauvegarderFichier(requestBodyBytes, contentType, timestamp);
            } else {
                // Sauvegarde directe du flux brut
                Path destination = uploadDirectory.resolve("soumission_" + timestamp + ".bin").normalize();
                if (destination.startsWith(uploadDirectory)) {
                    Files.write(destination, requestBodyBytes, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
                    safeFileName = destination.getFileName().toString();
                }
            }

            sendJsonResponse(exchange, 200, true, "Votre devoir a été transmis et enregistré avec succès avec la référence : " + safeFileName);

        } catch (Exception e) {
            System.err.println("Erreur lors du traitement de l'upload : " + e.getMessage());
            sendJsonResponse(exchange, 500, false, "Erreur interne lors de l'enregistrement du devoir : " + e.getMessage());
        }
    }

    private String extraireEtSauvegarderFichier(byte[] body, String contentType, String timestamp) throws IOException {
        String boundary = extraireBoundary(contentType);
        if (boundary == null) {
            Path dest = uploadDirectory.resolve("devoir_" + timestamp + ".bin").normalize();
            Files.write(dest, body, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            return dest.getFileName().toString();
        }

        // Recherche du nom du fichier original dans le header multipart
        String bodyText = new String(body, 0, Math.min(body.length, 4096), StandardCharsets.ISO_8859_1);
        String nomFichierOriginal = "devoir_" + timestamp + ".pdf";

        int fnIndex = bodyText.indexOf("filename=\"");
        if (fnIndex != -1) {
            int fnEnd = bodyText.indexOf("\"", fnIndex + 10);
            if (fnEnd != -1) {
                String extracted = bodyText.substring(fnIndex + 10, fnEnd);
                nomFichierOriginal = assainirNomFichier(extracted);
            }
        }

        // Vérification de sécurité de l'extension
        String ext = extraireExtension(nomFichierOriginal);
        if (!EXTENSIONS_AUTORISEES.contains(ext.toLowerCase())) {
            nomFichierOriginal = nomFichierOriginal + ".bin";
        }

        String finalName = timestamp + "_" + nomFichierOriginal;
        Path targetPath = uploadDirectory.resolve(finalName).normalize();

        // Protection anti Path Traversal
        if (!targetPath.startsWith(uploadDirectory)) {
            targetPath = uploadDirectory.resolve("safe_" + timestamp + "_" + nomFichierOriginal).normalize();
        }

        Files.write(targetPath, body, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        return targetPath.getFileName().toString();
    }

    private String extraireBoundary(String contentType) {
        int idx = contentType.indexOf("boundary=");
        if (idx != -1) {
            String b = contentType.substring(idx + 9).trim();
            if (b.startsWith("\"") && b.endsWith("\"") && b.length() >= 2) {
                b = b.substring(1, b.length() - 1);
            }
            return b;
        }
        return null;
    }

    private String assainirNomFichier(String nom) {
        if (nom == null || nom.trim().isEmpty()) {
            return "devoir_sans_nom.pdf";
        }
        // Suppression de tout chemin relatif ou séparateur de dossier
        nom = Paths.get(nom).getFileName().toString();
        // Remplacement des caractères dangereux
        nom = nom.replaceAll("[^a-zA-Z0-9._-]", "_");
        return nom;
    }

    private String extraireExtension(String nom) {
        int dot = nom.lastIndexOf('.');
        if (dot != -1 && dot < nom.length() - 1) {
            return nom.substring(dot + 1);
        }
        return "";
    }

    private void sendJsonResponse(HttpExchange exchange, int statusCode, boolean success, String message) throws IOException {
        String json = "{\"success\": " + success + ", \"message\": \"" + echapperJson(message) + "\"}";
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);

        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.sendResponseHeaders(statusCode, bytes.length);

        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }

    private String echapperJson(String text) {
        if (text == null) return "";
        return text.replace("\"", "\\\"").replace("\n", " ").replace("\r", "");
    }
}
