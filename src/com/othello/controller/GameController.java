package com.othello.controller;

import com.othello.model.Plateau;
import com.othello.network.GestionnaireReseau;
import javax.swing.JOptionPane;
import java.awt.Point;

public class GameController {
    private Plateau plateau;
    private int joueurActuel; 
    private IAController iaController;
    
    // Les 3 modes possibles
    private boolean modeContreIA = false; 
    private boolean modeLocal2Joueurs = false; // 👥 Mode jdid f nefs l-PC
    private boolean modeReseau = false;   
    private GestionnaireReseau gestionnaireReseau;

    public GameController(Plateau plateau) {
        this.plateau = plateau;
        this.joueurActuel = Plateau.NOIR; 
        this.iaController = new IAController(plateau);
    }

    public void setModeContreIA(boolean mode) { this.modeContreIA = mode; }
    public void setModeLocal2Joueurs(boolean mode) { this.modeLocal2Joueurs = mode; }
    public void setModeReseau(boolean mode) { this.modeReseau = mode; }
    public void setGestionnaireReseau(GestionnaireReseau gestionnaireReseau) { this.gestionnaireReseau = gestionnaireReseau; }

    public boolean gererClic(int ligne, int colonne) {
        // 1. Ila khtariتي le3b en ligne (2 PCs makhtalfin)
        if (modeReseau && gestionnaireReseau != null) {
            String role = gestionnaireReseau.getMonRole();
            if (role == null) return false; // Baqi ma-mconnectiyinch b 2
            if (role.equals("NOIR") && joueurActuel != Plateau.NOIR) return false;
            if (role.equals("BLANC") && joueurActuel != Plateau.BLANC) return false;
        }

        // Khdem l-coup f l-plateau
        boolean coupReussi = plateau.jouerCoup(ligne, colonne, joueurActuel);
        
        if (coupReussi) {
            changerDeTour();
            
            // Sifet l-coup l sa7bek f l-PC l-akhor via l-serveur
            if (modeReseau && gestionnaireReseau != null) {
                gestionnaireReseau.envoyerCoup(ligne, colonne);
            }

            // Ila knti la3eb contre IA, khliha t-tiri l-coup dyalha
            if (modeContreIA && joueurActuel == Plateau.BLANC) {
                faireJouerIA();
            }
            return true; 
        }
        return false; 
    }

    public void gererCoupReseau(int ligne, int colonne) {
        boolean coupReussi = plateau.jouerCoup(ligne, colonne, joueurActuel);
        if (coupReussi) {
            changerDeTour();
        }
    }

    private void changerDeTour() {
        int prochainJoueur = (joueurActuel == Plateau.NOIR) ? Plateau.BLANC : Plateau.NOIR;
        
        if (plateau.aDesCoupsValides(prochainJoueur)) {
            joueurActuel = prochainJoueur;
        } else if (plateau.aDesCoupsValides(joueurActuel)) {
            System.out.println("Tour sauté pour le joueur !");
        } else {
            verifierFinDePartie();
        }
    }

    private void faireJouerIA() {
        Point coupIA = iaController.choisirMeilleurCoup(Plateau.BLANC);
        if (coupIA != null) {
            plateau.jouerCoup(coupIA.x, coupIA.y, Plateau.BLANC);
        }
        changerDeTour();
    }

    private void verifierFinDePartie() {
        int noirs = plateau.compterPions(Plateau.NOIR);
        int blancs = plateau.compterPions(Plateau.BLANC);
        
        String message = "La partie est terminée !\n\nScore :\n" +
                         "⚫ Noir : " + noirs + "\n" +
                         "⚪ Blanc : " + blancs + "\n\n";
        
        if (noirs > blancs) message += "🏆 LE JOUEUR NOIR A GAGNÉ !";
        else if (blancs > noirs) message += "🏆 LE JOUEUR BLANC A GAGNÉ !";
        else message += "🤝 ÉGALITÉ PARFAITE !";
        
        JOptionPane.showMessageDialog(null, message, "Fin de Partie", JOptionPane.INFORMATION_MESSAGE);
    }

    public int getJoueurActuel() { return joueurActuel; }
}