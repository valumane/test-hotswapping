package hotswap;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.TimeUnit;
import javax.swing.JPanel;

public class Echelle extends JPanel {
    private static final int DUREE_SECONDES = 30;
    private static final long DUREE_NS = TimeUnit.SECONDS.toNanos(DUREE_SECONDES);
    private static final Color GRILLE = new Color(40, 65, 65);
    private static final Color TEXTE = new Color(180, 203, 198);
    private static final Color SIGNAL = new Color(106, 247, 163);

    private record Mesure(long instant, int valeur) {}
    private final Deque<Mesure> historique = new ArrayDeque<>();

    public Echelle(int valeur) {
        setBackground(new Color(17, 29, 31));
        setPreferredSize(new Dimension(560, 290));
        setValeur(valeur);
    }

    public void setValeur(int valeur) {
        long maintenant = System.nanoTime();
        historique.addLast(new Mesure(maintenant, valeur));
        // Garder le dernier palier qui traverse le bord gauche.
        while (maintenant - historique.getFirst().instant() > DUREE_NS) {
            Mesure precedente = historique.removeFirst();
            if (maintenant - historique.getFirst().instant() <= DUREE_NS) {
                historique.addFirst(precedente);
                break;
            }
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int gauche = 42, droite = getWidth() - 24;
        int haut = 54, bas = getHeight() - 34;
        Mesure actuelle = historique.getLast();

        g.setColor(SIGNAL);
        g.setFont(getFont().deriveFont(Font.BOLD, 18f));
        int valeur = actuelle.valeur();
        g.drawString("getN() = " + valeur + (surEchelle(valeur) ? "" : " (hors échelle)"), gauche, 30);

        g.setFont(getFont().deriveFont(12f));
        for (int n = 1; n <= 10; n++) {
            int y = bas - (n - 1) * (bas - haut) / 9;
            g.setColor(GRILLE);
            g.drawLine(gauche, y, droite, y);
            g.setColor(TEXTE);
            g.drawString(Integer.toString(n), 15, y + 4);
        }
        for (int age = 0; age <= DUREE_SECONDES; age += 5) {
            int x = droite - age * (droite - gauche) / DUREE_SECONDES;
            g.setColor(GRILLE);
            g.drawLine(x, haut, x, bas);
            g.setColor(TEXTE);
            String label = -age + " s";
            g.drawString(label, x - g.getFontMetrics().stringWidth(label) / 2, bas + 21);
        }

        g.setColor(SIGNAL);
        g.setStroke(new BasicStroke(2f));
        int dernierX = gauche, dernierY = bas;
        boolean dernierVisible = false;
        for (Mesure mesure : historique) {
            long age = Math.min(actuelle.instant() - mesure.instant(), DUREE_NS);
            int x = droite - (int) Math.round((double) age / DUREE_NS * (droite - gauche));
            if (dernierVisible) {
                g.drawLine(dernierX, dernierY, x, dernierY);
            }
            boolean visible = surEchelle(mesure.valeur());
            if (visible) {
                int y = bas - (mesure.valeur() - 1) * (bas - haut) / 9;
                if (dernierVisible) {
                    g.drawLine(x, dernierY, x, y);
                }
                dernierY = y;
            }
            dernierVisible = visible;
            dernierX = x;
        }
        if (dernierVisible) {
            g.fillOval(droite - 4, dernierY - 4, 8, 8);
        }
        g.dispose();
    }

    private static boolean surEchelle(int valeur) {
        return valeur >= 1 && valeur <= 10;
    }
}
