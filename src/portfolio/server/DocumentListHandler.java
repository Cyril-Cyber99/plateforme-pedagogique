package portfolio.server;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class DocumentListHandler implements HttpHandler {

    private final Path baseDirectory;

    public DocumentListHandler(String baseDir) {
        this.baseDirectory = Paths.get(baseDir).toAbsolutePath().normalize();
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");

        if (!"GET".equalsIgnoreCase(exchange.getRequestMethod())) {
            sendJson(exchange, 405, "[]");
            return;
        }

        String query = exchange.getRequestURI().getQuery();
        String dossier = getParam(query, "dossier");
        String classe  = getParam(query, "classe");
        String type    = getParam(query, "type");

        if (dossier == null || classe == null || type == null) {
            sendJson(exchange, 400, "[]");
            return;
        }

        Path dossierPath = baseDirectory.resolve(dossier).normalize();

        if (!dossierPath.startsWith(baseDirectory)) {
            sendJson(exchange, 403, "[]");
            return;
        }

        if (!Files.exists(dossierPath) || !Files.isDirectory(dossierPath)) {
            sendJson(exchange, 200, "[]");
            return;
        }

        String prefixe = classe.toLowerCase() + "_" + type.toLowerCase();
        List<String> fichiersTrouves = new ArrayList<>();

        try (DirectoryStream<Path> stream = Files.newDirectoryStream(dossierPath, "*.pdf")) {
            for (Path fichier : stream) {
                String nom = fichier.getFileName().toString().toLowerCase();
                if (nom.startsWith(prefixe)) {
                    fichiersTrouves.add(fichier.getFileName().toString());
                }
            }
        }

        fichiersTrouves.sort(String::compareTo);

        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < fichiersTrouves.size(); i++) {
            json.append("\"").append(fichiersTrouves.get(i).replace("\"", "\\\"")).append("\"");
            if (i < fichiersTrouves.size() - 1) json.append(",");
        }
        json.append("]");

        sendJson(exchange, 200, json.toString());
    }

    private String getParam(String query, String nom) {
        if (query == null) return null;
        for (String part : query.split("&")) {
            String[] kv = part.split("=", 2);
            if (kv.length == 2 && kv[0].equals(nom)) {
                return kv[1];
            }
        }
        return null;
    }

    private void sendJson(HttpExchange exchange, int status, String json) throws IOException {
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
}