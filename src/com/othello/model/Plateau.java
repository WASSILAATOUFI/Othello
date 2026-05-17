package com.othello.model;

public class Plateau {
    private int[][] grille;
    
    public static final int VIDE = 0;
    public static final int NOIR = 1;
    public static final int BLANC = 2;

    // Had l-matrices fihom l-itijahat b 8 (X o Y) bach n-tsarawo f la grille s7el
    private final int[][] DIRETIONS = {
        {-1, 0}, {1, 0}, {0, -1}, {0, 1},   // l-foq, l-te7t, l-lisar, l-limen
        {-1, -1}, {-1, 1}, {1, -1}, {1, 1}  // Diagonales (l-gons كاملين)
    };

    public Plateau() {
        grille = new int[8][8];
        initialiserPartie();
    }

    public void initialiserPartie() {
        // 1. Khwi la grille
        for (int l = 0; l < 8; l++) {
            for (int c = 0; c < 8; c++) {
                grille[l][c] = VIDE;
            }
        }
        // 2. 7et l-4 pions d l-bdaya f l-wessṭ nican
        grille[3][3] = BLANC;
        grille[3][4] = NOIR;
        grille[4][3] = NOIR;
        grille[4][4] = BLANC;
    }

    public int[][] getGrille() { return grille; }

    /**
     * 1. Had la fonction kat-chof wash l-joueur (couleur) 3ndo l-7aq y-le3b f (ligne, colonne)
     */
    public boolean estCoupValide(int ligne, int colonne, int couleur) {
        // Waer la blassa 3mra wla khra j l-plateau?
        if (ligne < 0 || ligne >= 8 || colonne < 0 || colonne >= 8 || grille[ligne][colonne] != VIDE) {
            return false;
        }

        int couleurAdversaire = (couleur == NOIR) ? BLANC : NOIR;

        // N-testew l-itijahat b 8 كاملين
        for (int[] dir : DIRETIONS) {
            int dl = dir[0]; // itijah l-sotor
            int dc = dir[1]; // itijah l-a3mida

            int l = ligne + dl;
            int c = colonne + dc;
            int nbPionsAdverses = 0;

            // N-bqawo mchadyn f had l-itijah 7ta n-lqao pion dyalna
            while (l >= 0 && l < 8 && c >= 0 && c < 8 && grille[l][c] == couleurAdversaire) {
                l += dl;
                c += dc;
                nbPionsAdverses++;
            }

            // Ila t-tsarina o lqina pion dyalna f l-khre, o kona dznna 3la pion adversaire b3da -> Coup Valide!
            if (nbPionsAdverses > 0 && l >= 0 && l < 8 && c >= 0 && c < 8 && grille[l][c] == couleur) {
                return true;
            }
        }
        return false; // Ila ma 7ṣrna walou f ga3 l-itijahat
    }

    /**
     * 2. Had la fonction kat-7et l-pion o kat-qleb l-pions dyal l-adversaire
     */
    public boolean jouerCoup(int ligne, int colonne, int couleur) {
        if (!estCoupValide(ligne, colonne, couleur)) {
            return false; // Ila l-coup makhdamch, madir walou
        }

        // 1. 7et l-pion jdid
        grille[ligne][colonne] = couleur;
        int couleurAdversaire = (couleur == NOIR) ? BLANC : NOIR;

        // 2. Qleb l-pions f l-itijahat li fihom l-7ṣra
        for (int[] dir : DIRETIONS) {
            int dl = dir[0];
            int dc = dir[1];

            int l = ligne + dl;
            int c = colonne + dc;
            int nbPionsAdverses = 0;

            while (l >= 0 && l < 8 && c >= 0 && c < 8 && grille[l][c] == couleurAdversaire) {
                l += dl;
                c += dc;
                nbPionsAdverses++;
            }

            // Ila had l-itijah fih l-7ṣra, ghadi n-rj3o n-qlbo l-pions كاملين
            if (nbPionsAdverses > 0 && l >= 0 && l < 8 && c >= 0 && c < 8 && grille[l][c] == couleur) {
                int l2 = ligne + dl;
                int c2 = colonne + dc;
                while (grille[l2][c2] == couleurAdversaire) {
                    grille[l2][c2] = couleur; // Kat-bdel l-couleur!
                    l2 += dl;
                    c2 += dc;
                }
            }
        }
        return true;
    }

    public void afficherConsole() {
        System.out.println("  0 1 2 3 4 5 6 7");
        for (int l = 0; l < 8; l++) {
            System.out.print(l + " ");
            for (int c = 0; c < 8; c++) {
                if (grille[l][c] == VIDE) System.out.print(". ");
                else if (grille[l][c] == NOIR) System.out.print("N ");
                else if (grille[l][c] == BLANC) System.out.print("B ");
            }
            System.out.println();
        }
    }
 // Zid had l-code f l-khre dyal la classe Plateau.java (9bel l-accolade l-khra)

    /**
     * Kat-7seb ch7al mn pion dyal wa7ed l-couleur f la grille daba
     */
    public int compterPions(int couleur) {
        int count = 0;
        for (int l = 0; l < 8; l++) {
            for (int c = 0; c < 8; c++) {
                if (grille[l][c] == couleur) count++;
            }
        }
        return count;
    }

    /**
     * Kat-chof wash had l-joueur (couleur) 3ndo ba9i au moins blassa wa7da فين y-le3b
     */
    public boolean aDesCoupsValides(int couleur) {
        for (int l = 0; l < 8; l++) {
            for (int c = 0; c < 8; c++) {
                if (estCoupValide(l, c, couleur)) return true;
            }
        }
        return false;
    }
}