import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class Application {

    public static void main(String[] args) {

        Color pink = new Color(255, 182, 193); // меко розово

        JFrame frame = new JFrame("Асинхронно зареждане на изображение");
        frame.setSize(400, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(pink);

        JTextField urlField = new JTextField();
        JButton loadButton = new JButton("Зареди");

        JLabel status = new JLabel("Въведи URL", SwingConstants.CENTER);
        JLabel imageLabel = new JLabel("Placeholder за на Граматиков тревата", SwingConstants.CENTER);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(pink);

        status.setOpaque(true);
        status.setBackground(pink);

        imageLabel.setOpaque(true);
        imageLabel.setBackground(pink);

        topPanel.add(urlField, BorderLayout.CENTER);
        topPanel.add(loadButton, BorderLayout.EAST);

        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(new JScrollPane(imageLabel), BorderLayout.CENTER);
        frame.add(status, BorderLayout.SOUTH);

        loadButton.addActionListener(e -> {

            status.setText("Зареждане...");
            imageLabel.setText("Loading...");
            imageLabel.setIcon(null);

            new Thread(() -> {
                try {
                    URL url = new URL(urlField.getText());
                    ImageIcon icon = new ImageIcon(url);

                    if (icon.getIconWidth() <= 0) {
                        throw new Exception("Invalid image");
                    }

                    SwingUtilities.invokeLater(() -> {
                        imageLabel.setText("");
                        imageLabel.setIcon(icon);
                        status.setText("Готово!");
                    });

                } catch (Exception ex) {
                    SwingUtilities.invokeLater(() -> {
                        imageLabel.setText("Placeholder");
                        imageLabel.setIcon(null);
                        status.setText("Невалиден линк! Граматиков е напушен!");
                    });
                }
            }).start();
        });

        frame.setVisible(true);
    }
}
