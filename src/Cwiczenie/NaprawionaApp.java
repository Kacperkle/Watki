package Cw;

import javax.swing.*;
import java.util.List;

public class NaprawionaApp extends JFrame {

    private JLabel statusLabel = new JLabel("Status: gotowy");
    private JButton startButton = new JButton("Start");

    public NaprawionaApp() {
        super("NAPRAWIONA WERSJA");

        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));
        add(startButton);
        add(statusLabel);

        startButton.addActionListener(e -> {
            startButton.setEnabled(false);

            new SwingWorker<Void, String>() {

                @Override
                protected Void doInBackground() throws Exception {
                    for (int i = 1; i <= 5; i++) {
                        Thread.sleep(1000);
                        publish("Pracuję... " + i + "s");
                    }
                    return null;
                }

                @Override
                protected void process(List<String> chunks) {
                    statusLabel.setText(chunks.get(chunks.size() - 1));
                }

                @Override
                protected void done() {
                    statusLabel.setText("Zakończono pomyślnie!");
                    startButton.setEnabled(true);
                }

            }.execute();
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(300, 150);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(NaprawionaApp::new);
    }
}
