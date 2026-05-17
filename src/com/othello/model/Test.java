package com.othello.model;

public class Test {
    public static void main(String[] args) {
        Plateau p = new Plateau();
        System.out.println("--- L-Plateau dyal l-bdaya ---");
        p.afficherConsole();

        System.out.println("\n--- Noir (N) ghadi y-le3b f (2, 3) ---");
        // Had l-coup ghadi y-7ser l-pion Blanc li f (3,3) bin (2,3) o (4,3)
        boolean ok = p.jouerCoup(2, 3, Plateau.NOIR);
        
        if (ok) {
            System.out.println("Coup s7i7! Ha l-plateau jdid:");
            p.afficherConsole(); // Ghadi t-chof l-pion (3,3) rje3 Noir!
        } else {
            System.out.println("Coup ghalat!");
        }
    }
}