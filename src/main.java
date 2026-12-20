import hotswap.Echelle;
import hotswap.Toto;
import java.awt.GraphicsEnvironment;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

class Main {
    public static void main(String[] args) throws InterruptedException {
        Toto x = new Toto(3);

        if (GraphicsEnvironment.isHeadless()) {
            while (true) {
                System.out.println(x.getN());
                Thread.sleep(1000);
            }
        }

        SwingUtilities.invokeLater(() -> afficher(x));
    }

    private static void afficher(Toto toto) {
        int valeur = toto.getN();
        Echelle echelle = new Echelle(valeur);
        JFrame fenetre = new JFrame("Oscilloscope de getN()");
        fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fenetre.add(echelle);
        fenetre.pack();
        fenetre.setMinimumSize(fenetre.getSize());
        fenetre.setLocationByPlatform(true);
        fenetre.setVisible(true);

        System.out.println(valeur);
        new Timer(1000, event -> {
            int resultat = toto.getN();
            echelle.setValeur(resultat);
            System.out.println(resultat);
        }).start();
    }
}
