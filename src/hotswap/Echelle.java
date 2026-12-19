package hotswap;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class Echelle extends JPanel {
    private static final Color ENCRE = new Color(32, 48, 62);
    private static final Color ACCENT = new Color(0, 115, 103);
    private int valeur;

    public Echelle(int valeur) {
        this.valeur = valeur;
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(440, 130));
    }

    public void setValeur(int valeur) {
        this.valeur = valeur;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int marge = 28;
        int largeur = getWidth() - 2 * marge;
        int axeY = getHeight() / 2 + 8;
        boolean horsEchelle = valeur < 1 || valeur > 10;

        g.setColor(ENCRE);
        g.setFont(getFont().deriveFont(Font.BOLD, 18f));
        g.drawString("getN() = " + valeur + (horsEchelle ? " (hors échelle)" : ""), marge, axeY - 38);
        g.setColor(new Color(188, 199, 205));
        g.fillRoundRect(marge, axeY - 2, largeur, 4, 4, 4);

        g.setFont(getFont().deriveFont(14f));
        FontMetrics mesures = g.getFontMetrics();
        for (int n = 1; n <= 10; n++) {
            int x = marge + (n - 1) * largeur / 9;
            g.setColor(ENCRE);
            g.drawLine(x, axeY, x, axeY + 6);
            String nombre = Integer.toString(n);
            g.drawString(nombre, x - mesures.stringWidth(nombre) / 2, axeY + 27);
            if (n == valeur) {
                g.setColor(ACCENT);
                g.fillOval(x - 8, axeY - 8, 16, 16);
            }
        }
        g.dispose();
    }
}
