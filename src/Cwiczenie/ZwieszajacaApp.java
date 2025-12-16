package Cw;

import javax.swing.*;

public class ZwieszajacaApp extends JFrame {

    private JLabel statusLabel = new JLabel("Status: gotowy");
    private JButton startButton = new JButton("Start");

    public ZwieszajacaApp() {
        super("ZAWIESZAJĄCA WERSJA");

        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));
        add(startButton);
        add(statusLabel);

        startButton.addActionListener(e -> {
            for (int i = 1; i <= 5; i++) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ex) {
                    ex.printStackTrace();
                }
                statusLabel.setText("Pracuję... " + i + "s");
            }
            statusLabel.setText("Zakończono blokadę.");
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(300, 150);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ZwieszajacaApp::new);
    }
}
