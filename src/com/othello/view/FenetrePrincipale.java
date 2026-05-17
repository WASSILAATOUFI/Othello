package com.othello.view;

import com.othello.controller.GameController;
import com.othello.model.Plateau;
import com.othello.network.GestionnaireReseau;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class FenetrePrincipale extends JFrame {

    private GrilleGraphique grilleGraphique;
    private Color fondPlateau = new Color(20, 140, 80);  // Vert classic par défaut
    private Color lignesPlateau = Color.BLACK;           // 🖤 Khṭoṭa k7al kima bghiti
    private JLabel lblTour;
    private JLabel lblScoreNoir;
    private JLabel lblScoreBlanc;
    private JLabel lblModeDiff;
    private JSlider sliderDiff;

    private Color colorSidebar = new Color(24, 24, 35);  // Dark Premium Blue
    private Color colorCard = new Color(34, 34, 48);
    private Color colorText = new Color(245, 246, 250);
    private Color colorPrimary = new Color(88, 101, 242);

    // Constructeur m9ad clear
    public FenetrePrincipale(int modeSelectionne, String ip) {
        setTitle("Othello Premium UI 🌍");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setSize(950, 650); 
        setLayout(new BorderLayout());

        Plateau plateau = new Plateau();
        GameController controller = new GameController(plateau);
        
        if (modeSelectionne == 1) controller.setModeContreIA(true);
        else if (modeSelectionne == 2) controller.setModeLocal2Joueurs(true);
        else if (modeSelectionne == 3) controller.setModeReseau(true);

        // 🟢 1. Plateau central b lines k7al par défaut
        grilleGraphique = new GrilleGraphique(plateau, controller, fondPlateau, lignesPlateau);
        grilleGraphique.setPreferredSize(new Dimension(600, 600)); 
        add(grilleGraphique, BorderLayout.CENTER);

        // 📂 2. Sidebar dial l-jennb
        JPanel sidebar = new JPanel();
        sidebar.setBackground(colorSidebar);
        sidebar.setPreferredSize(new Dimension(320, 650)); 
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(20, 20, 20, 20));

        // --- MATCH INFO ---
        JLabel lblInfo = new JLabel("MATCH INFO");
        lblInfo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblInfo.setForeground(colorPrimary);
        lblInfo.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(lblInfo);
        sidebar.add(Box.createRigidArea(new Dimension(0, 15)));

        lblModeDiff = new JLabel(modeSelectionne == 1 ? "Mode: Ordinateur (Moyen 🟡)" : "Mode: Multi-joueurs");
        lblModeDiff.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lblModeDiff.setForeground(new Color(180, 190, 220));
        lblModeDiff.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(lblModeDiff);
        sidebar.add(Box.createRigidArea(new Dimension(0, 15)));

        lblTour = new JLabel("Tour : ⚫ NOIR");
        lblTour.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTour.setForeground(colorText);
        lblTour.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(lblTour);
        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));

        // --- SCORES ---
        JPanel panelScores = new JPanel(new GridLayout(1, 2, 10, 0));
        panelScores.setBackground(colorSidebar);
        panelScores.setMaximumSize(new Dimension(280, 50));

        lblScoreNoir = new JLabel("⚫ Noir: 2", SwingConstants.CENTER);
        lblScoreNoir.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblScoreNoir.setForeground(colorText);
        
        lblScoreBlanc = new JLabel("⚪ Blanc: 2", SwingConstants.CENTER);
        lblScoreBlanc.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblScoreBlanc.setForeground(colorText);

        panelScores.add(lblScoreNoir);
        panelScores.add(lblScoreBlanc);
        sidebar.add(panelScores);

        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));
        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(55, 62, 90));
        sidebar.add(sep);
        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));

        // --- ⚙️ INTEGRATION DIAL SETTINGS F L-JENNB ---
        JPanel panelSettings = new JPanel();
        panelSettings.setBackground(colorCard);
        panelSettings.setLayout(new BoxLayout(panelSettings, BoxLayout.Y_AXIS));
        panelSettings.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(55, 62, 90), 1, true),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        panelSettings.setMaximumSize(new Dimension(280, 240));

        JLabel lblSettings = new JLabel("SETTINGS");
        lblSettings.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblSettings.setForeground(colorPrimary);
        lblSettings.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelSettings.add(lblSettings);
        panelSettings.add(Box.createRigidArea(new Dimension(0, 10)));

        // Difficulty Slider
        JLabel lblDiffText = new JLabel("Difficulty");
        lblDiffText.setForeground(colorText);
        lblDiffText.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblDiffText.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelSettings.add(lblDiffText);

        sliderDiff = new JSlider(1, 3, 2);
        sliderDiff.setBackground(colorCard);
        sliderDiff.setForeground(colorPrimary);
        sliderDiff.addChangeListener(e -> {
            if (modeSelectionne == 1) {
                int v = sliderDiff.getValue();
                if (v == 1) lblModeDiff.setText("Mode: Ordinateur (Facile 🟢)");
                if (v == 2) lblModeDiff.setText("Mode: Ordinateur (Moyen 🟡)");
                if (v == 3) lblModeDiff.setText("Mode: Ordinateur (Difficile 🔴)");
            }
        });
        panelSettings.add(sliderDiff);
        panelSettings.add(Box.createRigidArea(new Dimension(0, 15)));

        // Theme Row
        JLabel lblThemeText = new JLabel("Color Theme");
        lblThemeText.setForeground(colorText);
        lblThemeText.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblThemeText.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelSettings.add(lblThemeText);
        panelSettings.add(Box.createRigidArea(new Dimension(0, 5)));

        // Grille de boutons d'alwan f l-sidebar
        JPanel gridThemes = new JPanel(new GridLayout(2, 3, 8, 8));
        gridThemes.setBackground(colorCard);
        
        gridThemes.add(creeBoutonTheme(new Color(20, 140, 80)));   // Green
        gridThemes.add(creeBoutonTheme(new Color(160, 20, 20)));  // Red
        gridThemes.add(creeBoutonTheme(new Color(225, 185, 120))); // Sand
        gridThemes.add(creeBoutonTheme(new Color(110, 75, 55)));   // Brown
        gridThemes.add(creeBoutonTheme(new Color(20, 24, 45)));    // Midnight
        gridThemes.add(creeBoutonTheme(new Color(75, 65, 100)));   // Purple

        panelSettings.add(gridThemes);
        sidebar.add(panelSettings);

        add(sidebar, BorderLayout.EAST); 

        if (modeSelectionne == 3) {
            GestionnaireReseau réseau = new GestionnaireReseau(ip, 5000, controller, grilleGraphique);
            controller.setGestionnaireReseau(réseau);
        }

        // Action Bar
        JMenuBar menuBar = new JMenuBar();
        JMenu menuOptions = new JMenu("Options");
        JMenuItem itemQuitter = new JMenuItem("❌ Retour au Menu");
        itemQuitter.addActionListener(e -> {
            new MenuPrincipal().setVisible(true);
            this.dispose();
        });
        menuOptions.add(itemQuitter);
        menuBar.add(menuOptions);
        setJMenuBar(menuBar);

        // Timer refresh
        Timer timerMiseAJour = new Timer(200, e -> {
            int n = plateau.compterPions(Plateau.NOIR);
            int b = plateau.compterPions(Plateau.BLANC);
            lblScoreNoir.setText("⚫ Noir : " + n);
            lblScoreBlanc.setText("⚪ Blanc : " + b);
            
            if (controller.getJoueurActuel() == Plateau.NOIR) {
                lblTour.setText("Tour : ⚫ NOIR");
            } else {
                lblTour.setText("Tour : ⚪ BLANC");
            }
        });
        timerMiseAJour.start();

        pack();
        setLocationRelativeTo(null);
    }

    private JButton creeBoutonTheme(Color fond) {
        JButton btn = new JButton() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(fond);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                
                if (fondPlateau.equals(fond)) {
                    g2.setColor(Color.WHITE);
                    g2.setStroke(new BasicStroke(2f));
                    g2.drawRoundRect(1, 1, getWidth()-2, getHeight()-2, 10, 10);
                }
                int w = getWidth(); int h = getHeight();
                g2.setColor(Color.WHITE);  g2.fillOval(w/4-4, h/4-4, 8, 8); g2.fillOval(3*w/4-4, 3*h/4-4, 8, 8);
                g2.setColor(Color.BLACK);  g2.fillOval(3*w/4-4, h/4-4, 8, 8); g2.fillOval(w/4-4, 3*h/4-4, 8, 8);
                g2.dispose();
            }
        };
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(65, 40)); 
        
        btn.addActionListener(e -> {
            fondPlateau = fond;
            
            // 🚨 VERSION SAFE: Kan-bdlo l-background direct bla custom methods
            if (grilleGraphique != null) {
                grilleGraphique.setBackground(fond); 
                grilleGraphique.repaint();
            }
            repaint();
        });
        return btn;
    }
}