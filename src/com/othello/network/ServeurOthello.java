package com.othello.network;

import java.io.*;
import java.net.*;

public class ServeurOthello {
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("--- SERVEUR OTHELLO GLOBAL ---");
            System.out.println("Ytsenna l-le3aba f l-port 5000...");

            // 1. Connexion Joueur 1 (Noir)
            Socket j1Socket = serverSocket.accept();
            System.out.println("Joueur 1 (Noir) tconnecta mn l-3alam!");
            BufferedReader inJ1 = new BufferedReader(new InputStreamReader(j1Socket.getInputStream()));
            PrintWriter outJ1 = new PrintWriter(j1Socket.getOutputStream(), true);
            outJ1.println("ROLE:NOIR"); 

            // 2. Connexion Joueur 2 (Blanc)
            Socket j2Socket = serverSocket.accept();
            System.out.println("Joueur 2 (Blanc) tconnecta mn l-3alam!");
            BufferedReader inJ2 = new BufferedReader(new InputStreamReader(j2Socket.getInputStream()));
            PrintWriter outJ2 = new PrintWriter(j2Socket.getOutputStream(), true);
            outJ2.println("ROLE:BLANC"); 

            System.out.println("Le3ba global bdat daba!");

            // 3. Boucle dyal l-relayage dyal les coups
            while (true) {
                String coupJ1 = inJ1.readLine();
                if (coupJ1 == null) break;
                System.out.println("Serveur relayé: " + coupJ1);
                outJ2.println(coupJ1);

                String coupJ2 = inJ2.readLine();
                if (coupJ2 == null) break;
                System.out.println("Serveur relayé: " + coupJ2);
                outJ1.println(coupJ2);
            }

        } catch (IOException e) {
            System.out.println("Erreur f l-serveur global: " + e.getMessage());
        }
    }
}