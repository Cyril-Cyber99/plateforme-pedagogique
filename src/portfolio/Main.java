package portfolio;

import portfolio.server.WebServer;

import java.io.IOException;

/**
 * Point d'entrée principal de l'application.
 */
public class Main {

    public static void main(String[] args) {
        try {
            // Railway (et autres hébergeurs) fournissent le port via la variable PORT
            // Si elle n'existe pas (en local), on utilise 8080 par défaut
            int port = 8080;
            String portEnv = System.getenv("PORT");
            if (portEnv != null && !portEnv.isEmpty()) {
                port = Integer.parseInt(portEnv);
            }

            WebServer webServer = new WebServer(port);
            webServer.start();

        } catch (IOException e) {
            System.err.println("Erreur lors du démarrage du serveur HTTP : " + e.getMessage());
            e.printStackTrace();
        }
    }
}

