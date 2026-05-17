package com.othello.network;

import com.othello.controller.GameController;
import com.othello.view.GrilleGraphique;
import java.io.*;
import java.net.*;
import javax.swing.SwingUtilities;

public class GestionnaireReseau {
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private GameController controller;
    private GrilleGraphique view;
    private String monRole; 

    public GestionnaireReseau(String ipServeur, int port, GameController controller, GrilleGraphique view) {
        this.controller = controller;
        this.view = view;
        try {
            System.out.println("Connexion m3a l-serveur central f: " + ipServeur + "...");
            this.socket = new Socket(ipServeur, port);
            this.in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.out = new PrintWriter(socket.getOutputStream(), true);

            String response = in.readLine();
            if (response != null && response.startsWith("ROLE:")) {
                this.monRole = response.split(":")[1];
                System.out.println("Mon role f l-3alam: " + monRole);
            }

            ecouterReseau();

        } catch (IOException e) {
            System.out.println("Erreur f la connexion global: " + e.getMessage());
        }
    }

    public void envoyerCoup(int ligne, int colonne) {
        if (out != null) {
            out.println("COUP:" + ligne + "," + colonne);
        }
    }

    private void ecouterReseau() {
        new Thread(() -> {
            try {
                while (true) {
                    String msg = in.readLine();
                    if (msg == null) break;

                    if (msg.startsWith("COUP:")) {
                        String[] parts = msg.split(":")[1].split(",");
                        int l = Integer.parseInt(parts[0]);
                        int c = Integer.parseInt(parts[1]);

                        SwingUtilities.invokeLater(() -> {
                            controller.gererCoupReseau(l, c);
                            view.repaint();
                        });
                    }
                }
            } catch (IOException e) {
                System.out.println("Connexion tsalat m3a l-serveur global.");
            }
        }).start();
    }

    public String getMonRole() { return monRole; }
}
