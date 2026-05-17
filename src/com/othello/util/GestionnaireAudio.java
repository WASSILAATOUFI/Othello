package com.othello.util;

import javax.sound.sampled.*;
import java.io.File;

public class GestionnaireAudio {
    public static void jouerSon(String cheminFichier) {
        new Thread(() -> {
            try {
                File file = new File(cheminFichier);
                if (file.exists()) {
                    AudioInputStream audioIn = AudioSystem.getAudioInputStream(file);
                    Clip clip = AudioSystem.getClip();
                    clip.open(audioIn);
                    clip.start();
                }
            } catch (Exception e) {
                System.out.println("Errer f l-صوت: " + e.getMessage());
            }
        }).start();
    }
}