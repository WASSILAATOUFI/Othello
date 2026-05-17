package com.othello.view;

import com.othello.controller.GameController;
import com.othello.model.Plateau;
import com.othello.util.GestionnaireAudio;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class GrilleGraphique extends JPanel {
    private Plateau plateau;
    private GameController controller;
    private int tailleCase = 75;
    private Color couleurFond;
    private Color couleurLignes;

    public GrilleGraphique(Plateau plateau, GameController controller, Color fond, Color lignes) {
        this.plateau = plateau;
        this.controller = controller;
        this.couleurFond = fond;
        this.couleurLignes = lignes;
        
        // Zdna 40 pixels f l-foq dyal l-Score
        setPreferredSize(new Dimension(8 * tailleCase, 8 * tailleCase + 40));
        setBackground(couleurFond);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int colonne = e.getX() / tailleCase;
                int ligne = (e.getY() - 40) / tailleCase; // Decalage 3la 7sab l-score

                if (ligne >= 0 && ligne < 8 && colonne >= 0 && colonne < 8) {
                    boolean coupValide = controller.gererClic(ligne, colonne);
                    if (coupValide) {
                        GestionnaireAudio.jouerSon("src/pose.wav"); // 🎵 Tleq ṣowt d l-pion
                        repaint();
                    }
                }
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // 1. Rsm barra d l-Score f l-foq
        g2d.setColor(new Color(30, 30, 30));
        g2d.fillRect(0, 0, getWidth(), 40);
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 16));
        
        int n = plateau.compterPions(Plateau.NOIR);
        int b = plateau.compterPions(Plateau.BLANC);
        g2d.drawString("⚫ Noir : " + n + "   |   ⚪ Blanc : " + b + "   |   Tour: " + 
                       (controller.getJoueurActuel() == Plateau.NOIR ? "Noir" : "Blanc"), 20, 25);

        // 2. Rsm la grille
        int[][] grille = plateau.getGrille();
        for (int l = 0; l < 8; l++) {
            for (int c = 0; c < 8; c++) {
                int x = c * tailleCase;
                int y = l * tailleCase + 40;

                g2d.setColor(couleurLignes);
                g2d.drawRect(x, y, tailleCase, tailleCase);

                int contenu = grille[l][c];
                if (contenu != Plateau.VIDE) {
                    if (contenu == Plateau.NOIR) {
                        g2d.setColor(Color.BLACK);
                        g2d.fillOval(x + 6, y + 6, tailleCase - 12, tailleCase - 12);
                    } else if (contenu == Plateau.BLANC) {
                        g2d.setColor(Color.WHITE);
                        g2d.fillOval(x + 6, y + 6, tailleCase - 12, tailleCase - 12);
                    }
                }
            }
        }
    }
}