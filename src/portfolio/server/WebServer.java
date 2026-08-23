package portfolio.server;

import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;

/**
 * Classe responsable de la création, configuration et du démarrage
 * du serveur HTTP avec les API standard du JDK (com.sun.net.httpserver).
 */
public class WebServer {

    private final int port;
    private HttpServer server;

    public WebServer(int port) {
        this.port = port;
    }

    /**
     * Démarre le serveur HTTP et enregistre nos routes.
     */
    public void start() throws IOException {
        // 1. Création du serveur HTTP
        server = HttpServer.create(new InetSocketAddress(port), 0);

        // 2a. API dépôt des devoirs élèves
        server.createContext("/api/devoirs/upload", new UploadHandler("storage/uploads"));

        // 2b. API liste automatique des PDFs par classe et type
        server.createContext("/api/documents", new DocumentListHandler("web/documents"));

        // 2c. Tableau de bord administrateur
        server.createContext("/admin", new AdminHandler("storage/uploads"));

        // 2d. Accès aux fichiers uploadés (pour téléchargement depuis le tableau de bord)
        server.createContext("/storage", new StaticFileHandler("storage"));

        // 3. Gestionnaire de fichiers statiques (HTML, CSS, JS, PDF publics)
        server.createContext("/", new StaticFileHandler("web"));

        // 4. Exécuteur par défaut
        server.setExecutor(null);

        // 5. Lancement
        server.start();

        System.out.println("=================================================");
        System.out.println("  Portfolio & Plateforme Pedagogique");
        System.out.println("  Prof. Koffi Cyril SEPLEDJI - Mathematiques");
        System.out.println("  Serveur HTTP demarre avec succes !");
        System.out.println("  Adresse : http://localhost:" + port);
        System.out.println("  Admin   : http://localhost:" + port + "/admin");
        System.out.println("  Dossier statique : ./web");
        System.out.println("  Dossier depots   : ./storage/uploads");
        System.out.println("=================================================");
    }

    /**
     * Arrête proprement le serveur HTTP.
     */
    public void stop() {
        if (server != null) {
            server.stop(0);
            System.out.println("Serveur HTTP arrete.");
        }
    }
}
