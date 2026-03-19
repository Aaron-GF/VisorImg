import javax.swing.*;
import java.awt.*;

public class App extends JFrame {

    private JLabel labelImg;
    private JButton loadBtn;
    private JFileChooser fileSelector;

    public App() {
        windowSetup();
        startComponents();
        setupEvents();
    }

    private void windowSetup() {
        setTitle("VisorImg");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
    }

    private void startComponents() {
        labelImg = new JLabel("Selecciona una imagen", SwingConstants.CENTER);
        loadBtn = new JButton("Cargar imagen");

        add(labelImg, BorderLayout.CENTER);
        add(loadBtn, BorderLayout.SOUTH);
    }

    private void setupEvents() {
        loadBtn.addActionListener(e -> openFileSelector());
    }

    private void openFileSelector() {
        fileSelector = new JFileChooser();
        int result = fileSelector.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            String path = fileSelector.getSelectedFile().getAbsolutePath();
            System.out.println("Has elegido: " + path);
            updateImage(path);
        }
    }

    private void updateImage(String path) {
        ImageIcon originalIcon = new ImageIcon(path);
        Image img = originalIcon.getImage();
        Image scaledImg = img.getScaledInstance(800, 600, Image.SCALE_SMOOTH);

        labelImg.setIcon(new ImageIcon(scaledImg));
        labelImg.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new App().setVisible(true);
        });
    }
}
