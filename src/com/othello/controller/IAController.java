package com.othello.controller;

import com.othello.model.Plateau;
import java.awt.Point;

public class IAController {
    private Plateau plateau;

    public IAController(Plateau plateau) {
        this.plateau = plateau;
    }

    // Had la fonction kat-qleb 3la fyn gha y-le3b l-PC
    public Point choisirMeilleurCoup(int couleurIA) {
        Point meilleurCoup = null;
        int maxPionsRetournes = -1;

        // Tsara f la grille كاملة (8x8)
        for (int l = 0; l < 8; l++) {
            for (int c = 0; c < 8; c++) {
                // Ila kan l-coup s7i7 f had (l, c)
                if (plateau.estCoupValide(l, c, couleurIA)) {
                    // Simuler chno ghadi ywqe3 (Ne7sbo ch7al gha y-qleb mn pion)
                    int pionsGagnes = calculerPionsSimules(l, c, couleurIA);
                    
                    // Ila had l-blassa kat-rbe7 pions ktr mn l-baqin, n-khtaroha
                    if (pionsGagnes > maxPionsRetournes) {
                        maxPionsRetournes = pionsGagnes;
                        meilleurCoup = new Point(l, c);
                    }
                }
            }
        }
        return meilleurCoup; // Ghadi y-rj3 lina (ligne, colonne) l-wa3ra
    }

    // Fonction sghira ghir bach t-7seb ch7al mn pion gha y-tqleb f l-itijahat b 8
    private int calculerPionsSimules(int ligne, int colonne, int couleur) {
        int[][] grille = plateau.getGrille();
        int couleurAdversaire = (couleur == Plateau.NOIR) ? Plateau.BLANC : Plateau.NOIR;
        int total = 0;

        int[][] directions = {{-1,0}, {1,0}, {0,-1}, {0,1}, {-1,-1}, {-1,1}, {1,-1}, {1,1}};

        for (int[] dir : directions) {
            int l = ligne + dir[0];
            int c = colonne + dir[1];
            int count = 0;

            while (l >= 0 && l < 8 && c >= 0 && c < 8 && grille[l][c] == couleurAdversaire) {
                l += dir[0];
                c += dir[1];
                count++;
            }
            // Hna فين mṣewwba: `couleur` f blast `courier`
            if (count > 0 && l >= 0 && l < 8 && c >= 0 && c < 8 && grille[l][c] == couleur) {
                total += count;
            }
        }
        return total;
    }
}