package portfolio.server;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Gestionnaire HTTP pour servir les fichiers statiques (HTML, CSS, JS, Images, PDF).
 * Inclut la détection des types MIME et la protection contre les attaques par Path Traversal.
 */
public class StaticFileHandler implements HttpHandler {

    private final Path baseDirectory;

    /**
     * @param baseDir Le répertoire racine contenant les fichiers statiques (ex: "web").
     */
    public StaticFileHandler(String baseDir) {
        this.baseDirectory = Paths.get(baseDir).toAbsolutePath().normalize();
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String method = exchange.getRequestMethod();

        // 1. Vérification de la méthode HTTP (seuls GET et HEAD sont autorisés pour les fichiers statiques)
        if (!"GET".equalsIgnoreCase(method) && !"HEAD".equalsIgnoreCase(method)) {
            sendErrorResponse(exchange, 405, "405 Method Not Allowed - Seules les requêtes GET et HEAD sont acceptées.");
            return;
        }

        // 2. Récupération et normalisation de l'URI demandée
        String rawPath = exchange.getRequestURI().getPath();
        if (rawPath == null || rawPath.isEmpty() || rawPath.equals("/")) {
            rawPath = "/index.html";
        } else if (rawPath.endsWith("/")) {
            rawPath += "index.html";
        }

        // Suppression du slash initial pour la résolution relative
        String relativePath = rawPath.startsWith("/") ? rawPath.substring(1) : rawPath;

        // 3. Résolution sécurisée du chemin physique
        Path requestedFile = baseDirectory.resolve(relativePath).normalize();

        // Sécurité critique : vérification anti-Path Traversal
        if (!requestedFile.startsWith(baseDirectory)) {
            sendErrorResponse(exchange, 403, "403 Forbidden - Accès refusé.");
            return;
        }

        // 4. Vérification de l'existence du fichier physique (et qu'il ne s'agit pas d'un répertoire)
        if (!Files.exists(requestedFile) || Files.isDirectory(requestedFile)) {
            sendErrorResponse(exchange, 404, "404 Not Found - Le fichier demandé n'existe pas : " + rawPath);
            return;
        }

        // 5. Détection du type MIME
        String mimeType = determineMimeType(requestedFile);

        // 6. Envoi de la réponse
        long fileSize = Files.size(requestedFile);
        exchange.getResponseHeaders().set("Content-Type", mimeType);

        if ("HEAD".equalsIgnoreCase(method)) {
            exchange.sendResponseHeaders(200, -1);
            exchange.close();
            return;
        }

        exchange.sendResponseHeaders(200, fileSize);
        try (OutputStream os = exchange.getResponseBody()) {
            Files.copy(requestedFile, os);
        }
    }

    /**
     * Détermine le type MIME approprié en fonction de l'extension du fichier.
     */
    private String determineMimeType(Path path) {
        String filename = path.getFileName().toString().toLowerCase();

        if (filename.endsWith(".html") || filename.endsWith(".htm")) {
            return "text/html; charset=UTF-8";
        } else if (filename.endsWith(".css")) {
            return "text/css; charset=UTF-8";
        } else if (filename.endsWith(".js")) {
            return "application/javascript; charset=UTF-8";
        } else if (filename.endsWith(".json")) {
            return "application/json; charset=UTF-8";
        } else if (filename.endsWith(".png")) {
            return "image/png";
        } else if (filename.endsWith(".jpg") || filename.endsWith(".jpeg")) {
            return "image/jpeg";
        } else if (filename.endsWith(".gif")) {
            return "image/gif";
        } else if (filename.endsWith(".svg")) {
            return "image/svg+xml";
        } else if (filename.endsWith(".ico")) {
            return "image/x-icon";
        } else if (filename.endsWith(".pdf")) {
            return "application/pdf";
        } else if (filename.endsWith(".txt")) {
            return "text/plain; charset=UTF-8";
        }

        return "application/octet-stream";
    }

    /**
     * Envoie une réponse d'erreur HTTP structurée au format HTML.
     */
    private void sendErrorResponse(HttpExchange exchange, int statusCode, String message) throws IOException {
        String htmlError = "<!DOCTYPE html>"
                + "<html lang=\"fr\">"
                + "<head><meta charset=\"UTF-8\"><title>Erreur " + statusCode + "</title>"
                + "<style>"
                + "body { font-family: 'Segoe UI', Arial, sans-serif; background-color: #f8fafc; color: #334155; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }"
                + ".card { background: white; padding: 2.5rem; border-radius: 12px; box-shadow: 0 4px 6px -1px rgba(0,0,0,0.1); max-width: 500px; text-align: center; border-top: 4px solid #ef4444; }"
                + "h1 { color: #dc2626; margin-top: 0; font-size: 1.8rem; }"
                + "p { line-height: 1.6; margin-bottom: 1.5rem; }"
                + "a { display: inline-block; background-color: #2563eb; color: white; padding: 0.6rem 1.2rem; text-decoration: none; border-radius: 6px; font-weight: 500; }"
                + "a:hover { background-color: #1d4ed8; }"
                + "</style></head>"
                + "<body>"
                + "<div class=\"card\">"
                + "<h1>Erreur " + statusCode + "</h1>"
                + "<p>" + message + "</p>"
                + "<a href=\"/\">Retour à l'accueil</a>"
                + "</div>"
                + "</body></html>";

        byte[] responseBytes = htmlError.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        exchange.sendResponseHeaders(statusCode, responseBytes.length);

        try (OutputStream os = exchange.getResponseBody()) {
            os.write(responseBytes);
        }
    }
}
