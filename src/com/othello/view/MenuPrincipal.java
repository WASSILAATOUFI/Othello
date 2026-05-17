package com.othello.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;

public class MenuPrincipal extends JFrame {

    // Palette d'alwan premium (Cyber Slate Theme)
    private Color colorBgTop = new Color(18, 18, 26);
    private Color colorBgBottom = new Color(28, 30, 48);
    private Color colorText = new Color(245, 246, 250);
    private Color colorSubText = new Color(140, 145, 175);
    private Color colorPrimary = new Color(88, 101, 242);     // Discord Blue/Purple
    private Color colorAccentNeon = new Color(0, 230, 118);  // Neon Green accent

    public MenuPrincipal() {
        setTitle("Othello Neo-Premium 👑");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setSize(520, 640);
        setLocationRelativeTo(null);

        // 🌌 Main Panel fih Gradient Dynamic Custom
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                GradientPaint gp = new GradientPaint(0, 0, colorBgTop, 0, getHeight(), colorBgBottom);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                
                // Tech grid pattern discrete f l-background
                g2.setColor(new Color(255, 255, 255, 3));
                for(int i=0; i<getWidth(); i+=30) g2.drawLine(i, 0, i, getHeight());
                for(int j=0; j<getHeight(); j+=30) g2.drawLine(0, j, getWidth(), j);
                
                g2.dispose();
            }
        };
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(new EmptyBorder(50, 45, 40, 45));

        // 👑 TITLE LOGO DESIGN
        JLabel lblTitle = new JLabel("O T H E L L O");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 36));
        lblTitle.setForeground(colorText);
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(lblTitle);

        JLabel lblBadge = new JLabel("PREMIUM EDITION");
        lblBadge.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblBadge.setForeground(colorAccentNeon);
        lblBadge.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(lblBadge);
        
        mainPanel.add(Box.createRigidArea(new Dimension(0, 45)));

        // 🤖 Buttons List (Solo, Local, Network)
        JButton btnSolo = creeBoutonPremium("🤖  Contre IA (Ordinateur)", "Jouer solo face à une intelligence artificielle");
        btnSolo.addActionListener(e -> {
            new FenetrePrincipale(1, null).setVisible(true);
            this.dispose();
        });
        mainPanel.add(btnSolo);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 18)));

        JButton btnLocal = creeBoutonPremium("👥  Multi-joueurs Local", "Affronter un ami sur le même écran");
        btnLocal.addActionListener(e -> {
            new FenetrePrincipale(2, null).setVisible(true);
            this.dispose();
        });
        mainPanel.add(btnLocal);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 18)));

        JButton btnReseau = creeBoutonPremium("🌍  Match en Réseau (LAN)", "Rejoindre une partie en ligne via IP");
        btnReseau.addActionListener(e -> {
            String ipInput = JOptionPane.showInputDialog(this, "Entrez l'adresse IP du serveur :", "127.0.0.1");
            if (ipInput != null && !ipInput.trim().isEmpty()) {
                new FenetrePrincipale(3, ipInput).setVisible(true);
                this.dispose();
            }
        });
        mainPanel.add(btnReseau);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 35)));

        // ❌ Close Button
        JButton btnQuitter = new JButton("QUIT GAME") {
            @Override
            protected void paintComponent(Graphics g) {
                // Invisible clean button
                super.paintComponent(g);
            }
        };
        btnQuitter.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnQuitter.setForeground(new Color(255, 90, 95));
        btnQuitter.setContentAreaFilled(false);
        btnQuitter.setBorderPainted(false);
        btnQuitter.setFocusPainted(false);
        btnQuitter.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnQuitter.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnQuitter.addActionListener(e -> System.exit(0));
        
        // Hover effect dial exit
        btnQuitter.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btnQuitter.setForeground(Color.WHITE); }
            public void mouseExited(MouseEvent e) { btnQuitter.setForeground(new Color(255, 90, 95)); }
        });
        
        mainPanel.add(btnQuitter);

        add(mainPanel);
    }

    // 🎨 CUSTOM PREMIUM BUTTON BUILDER M3A GLOW & SUBTITLE
    private JButton creeBoutonPremium(String titre, String description) {
        JButton btn = new JButton() {
            private boolean isHovered = false;

            {
                // Listener hna da7el bach n-gérer hover smooth refresh
                addMouseListener(new MouseAdapter() {
                    @Override public void mouseEntered(MouseEvent e) { isHovered = true; repaint(); }
                    @Override public void mouseExited(MouseEvent e) { isHovered = false; repaint(); }
                });
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

                // 🌟 Card Box Background style change clear on hover
                if (isHovered) {
                    g2.setColor(new Color(42, 45, 69)); // Slate background more bright
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
                    
                    // Left glow border accent
                    g2.setColor(colorPrimary);
                    g2.fillRoundRect(0, 0, 6, getHeight(), 16, 16);
                } else {
                    g2.setColor(new Color(33, 35, 52)); // Dark Slate stable
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
                    
                    g2.setColor(new Color(255, 255, 255, 10)); // Discrete grey line
                    g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
                }

                // 📝 Drawing Title Text
                g2.setFont(new Font("Segoe UI", Font.BOLD, 15));
                g2.setColor(isHovered ? Color.WHITE : colorText);
                g2.drawString(titre, 25, 28);

                // 📝 Drawing Subtitle Text smaller lower down
                g2.setFont(new Font("Segoe UI", Font.PLAIN, 11));
                g2.setColor(colorSubText);
                g2.drawString(description, 25, 46);

                g2.dispose();
            }
        };

        btn.setMaximumSize(new Dimension(430, 62));
        btn.setPreferredSize(new Dimension(430, 62));
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return btn;
    }

    public static void main(String[] args) {
        // Run with UI smooth style
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch(Exception e) {}
        SwingUtilities.invokeLater(() -> {
            new MenuPrincipal().setVisible(true);
        });
    }
}