package portfolio.server;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class AdminHandler implements HttpHandler {

    private static final String MOT_DE_PASSE = "prof2026";
    private static final String SESSION_TOKEN = Long.toHexString(System.currentTimeMillis());
    private final Path uploadsDirectory;

    public AdminHandler(String uploadsDir) {
        this.uploadsDirectory = Paths.get(uploadsDir).toAbsolutePath().normalize();
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String method = exchange.getRequestMethod();
        String query  = exchange.getRequestURI().getQuery();

        if ("GET".equalsIgnoreCase(method)) {
            if (query != null && query.contains("token=" + SESSION_TOKEN)) {
                sendHtml(exchange, 200, pageDashboard());
            } else {
                sendHtml(exchange, 200, pageConnexion(false));
            }
        } else if ("POST".equalsIgnoreCase(method)) {
            String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            String mdpSaisi = extraireParam(body, "password");
            if (MOT_DE_PASSE.equals(mdpSaisi)) {
                exchange.getResponseHeaders().set("Location", "/admin?token=" + SESSION_TOKEN);
                exchange.sendResponseHeaders(302, -1);
                exchange.close();
            } else {
                sendHtml(exchange, 200, pageConnexion(true));
            }
        } else {
            exchange.sendResponseHeaders(405, -1);
            exchange.close();
        }
    }

    private String pageConnexion(boolean erreur) {
        String msgErreur = erreur
            ? "<div style='background:#450a0a;border:1px solid #ef4444;color:#fca5a5;"
              + "border-radius:8px;padding:.75rem;margin-bottom:1rem'>Mot de passe incorrect.</div>"
            : "";
        return "<!DOCTYPE html><html lang='fr'><head><meta charset='UTF-8'>"
            + "<meta name='viewport' content='width=device-width,initial-scale=1'>"
            + "<title>Admin - Connexion</title>"
            + "<style>"
            + "body{font-family:sans-serif;background:#0f172a;display:flex;"
            + "justify-content:center;align-items:center;min-height:100vh;margin:0}"
            + ".card{background:#1e293b;border-radius:16px;padding:2.5rem;"
            + "width:100%;max-width:400px;border:1px solid #334155}"
            + "h1{color:#f1f5f9;text-align:center;margin-bottom:1.5rem;font-size:1.3rem}"
            + "label{display:block;color:#94a3b8;font-size:.85rem;margin-bottom:.4rem}"
            + "input{width:100%;padding:.75rem;background:#0f172a;border:1px solid #334155;"
            + "border-radius:8px;color:#f1f5f9;font-size:1rem;box-sizing:border-box}"
            + "button{width:100%;margin-top:1rem;padding:.85rem;background:#3b82f6;"
            + "border:none;border-radius:8px;color:white;font-size:1rem;cursor:pointer}"
            + "button:hover{background:#2563eb}"
            + "a{display:block;text-align:center;margin-top:1rem;color:#64748b;text-decoration:none}"
            + "</style></head><body>"
            + "<div class='card'>"
            + "<h1>&#128274; Espace Administrateur</h1>"
            + msgErreur
            + "<form method='POST' action='/admin'>"
            + "<label for='pw'>Mot de passe</label>"
            + "<input type='password' id='pw' name='password' autofocus required>"
            + "<button type='submit'>Se connecter</button>"
            + "</form>"
            + "<a href='/'>&#8592; Retour au site</a>"
            + "</div></body></html>";
    }

    private String pageDashboard() {
        List<String> fichiers = new ArrayList<>();
        if (Files.exists(uploadsDirectory) && Files.isDirectory(uploadsDirectory)) {
            try (DirectoryStream<Path> stream = Files.newDirectoryStream(uploadsDirectory)) {
                for (Path f : stream) {
                    if (!Files.isDirectory(f)) fichiers.add(f.getFileName().toString());
                }
            } catch (IOException e) { /* ignore */ }
            fichiers.sort((a, b) -> b.compareTo(a));
        }

        StringBuilder lignes = new StringBuilder();
        if (fichiers.isEmpty()) {
            lignes.append("<tr><td colspan='4' style='text-align:center;padding:2rem;color:#64748b'>"
                + "Aucun devoir depose pour le moment.</td></tr>");
        } else {
            for (int i = 0; i < fichiers.size(); i++) {
                String nom = fichiers.get(i);
                String date = nom.length() >= 15 ? formatDate(nom.substring(0, 15)) : "-";
                lignes.append("<tr>")
                      .append("<td>").append(i + 1).append("</td>")
                      .append("<td style='word-break:break-all'>").append(escapeHtml(nom)).append("</td>")
                      .append("<td>").append(date).append("</td>")
                      .append("<td><a href='/api/devoirs/download?fichier=").append(escapeHtml(nom))
                      .append("' style='background:#1d4ed8;color:white;padding:.4rem .9rem;"
                            + "border-radius:6px;text-decoration:none' download>Telecharger</a></td>")
                      .append("</tr>");
            }
        }

        return "<!DOCTYPE html><html lang='fr'><head><meta charset='UTF-8'>"
            + "<meta name='viewport' content='width=device-width,initial-scale=1'>"
            + "<title>Tableau de Bord Admin</title>"
            + "<style>"
            + "body{font-family:sans-serif;background:#0f172a;color:#e2e8f0;margin:0}"
            + "header{background:#1e293b;padding:1rem 2rem;display:flex;"
            + "justify-content:space-between;align-items:center;border-bottom:1px solid #334155}"
            + "header h1{color:#f1f5f9;font-size:1.2rem}"
            + ".container{max-width:1000px;margin:2rem auto;padding:0 1.5rem}"
            + ".stat{background:#1e293b;border:1px solid #334155;border-radius:12px;"
            + "padding:1.5rem;margin-bottom:2rem;text-align:center}"
            + ".num{font-size:2.5rem;font-weight:700;color:#3b82f6}"
            + ".lbl{color:#64748b;margin-top:.3rem}"
            + "h2{margin-bottom:1rem;color:#f1f5f9}"
            + "table{width:100%;border-collapse:collapse;background:#1e293b;"
            + "border-radius:12px;overflow:hidden;border:1px solid #334155}"
            + "th{padding:.9rem 1rem;text-align:left;font-size:.8rem;color:#64748b;background:#0f172a}"
            + "td{padding:.85rem 1rem;border-top:1px solid #334155;font-size:.9rem;color:#cbd5e1}"
            + "tr:hover td{background:#0f172a}"
            + ".nav{color:#94a3b8;text-decoration:none;background:#334155;"
            + "padding:.4rem 1rem;border-radius:6px;font-size:.85rem}"
            + ".nav:hover{background:#475569}"
            + "</style></head><body>"
            + "<header>"
            + "<h1>&#128202; Tableau de Bord - Prof. SEPLEDJI</h1>"
            + "<div style='display:flex;gap:1rem'>"
            + "<a href='/' class='nav'>Site public</a>"
            + "<a href='/admin' class='nav'>Deconnexion</a>"
            + "</div></header>"
            + "<div class='container'>"
            + "<div class='stat'>"
            + "<div class='num'>" + fichiers.size() + "</div>"
            + "<div class='lbl'>Devoir(s) recu(s)</div>"
            + "</div>"
            + "<h2>&#128229; Devoirs deposes par les eleves</h2>"
            + "<table><thead><tr>"
            + "<th>#</th><th>Fichier</th><th>Date de depot</th><th>Action</th>"
            + "</tr></thead><tbody>"
            + lignes
            + "</tbody></table></div></body></html>";
    }

    private String extraireParam(String body, String nom) {
        if (body == null) return "";
        for (String part : body.split("&")) {
            String[] kv = part.split("=", 2);
            if (kv.length == 2 && kv[0].equals(nom))
                return java.net.URLDecoder.decode(kv[1], StandardCharsets.UTF_8);
        }
        return "";
    }

    private String formatDate(String ts) {
        try {
            String d = ts.replace("_", "");
            return d.substring(6, 8) + "/" + d.substring(4, 6) + "/" + d.substring(0, 4)
                 + " " + d.substring(8, 10) + "h" + d.substring(10, 12);
        } catch (Exception e) {
            return ts;
        }
    }

    private String escapeHtml(String t) {
        return t.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    private void sendHtml(HttpExchange exchange, int status, String html) throws IOException {
        byte[] bytes = html.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
}
