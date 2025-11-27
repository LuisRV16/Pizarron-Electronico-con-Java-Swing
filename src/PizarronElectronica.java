import java.awt.*;
import java.awt.event.*;
import java.util.logging.*;
import javax.swing.*;

public class PizarronElectronica extends JFrame {

    private final JPanel panel;
    private final JLabel texto;

    public PizarronElectronica() {

        super("Pizarrón Electrónico");
        this.setLayout(null);
        this.getContentPane().setBackground(Color.black);

        panel = new JPanel();
        texto = new JLabel("Tec Madero");
        panel.setPreferredSize(new Dimension(640, 480));
        panel.setBounds(0, 0, 640, 480);
        panel.setBackground(Color.GREEN);
        panel.setLayout(null);
        texto.setBounds(0, 190, 220, 100);
        texto.setFont(new Font("Arial", 1, 40));
        texto.setForeground(Color.YELLOW);
        panel.add(texto);
        this.add(panel);

        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                System.exit(0);
            }
        });
    }

    private class HiloAnimacion extends Thread {

        @Override
        public void run() {

            int i = 0;
            while (true) {
                i++;
                try {
                    if (i >= 630) {
                        i = 0;
                    }
                    texto.setLocation(i, texto.getY());
                    Thread.sleep(5);
                } catch (InterruptedException ex) {
                    Logger.getLogger(PizarronElectronica.class.getName()).log(Level.SEVERE, null, ex);
                    break;
                }
            }
        }
    }

    public void iniciarAnimacion() {
        HiloAnimacion animacion = new HiloAnimacion();
        animacion.start();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            PizarronElectronica frame = new PizarronElectronica();

            frame.setVisible(true);

            frame.iniciarAnimacion();
            
            frame.setSize(640, 480);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setResizable(false);

        });
        
    }

}