import javax.swing.*;
import java.awt.*;

public class App extends JFrame {

    private JLabel labelImg;
    private JButton loadBtn;
    private JFileChooser fileSelector;

    public App() {
        windowSetup();
        initComponents();
        setupEvents();
    }

    private void windowSetup() {
        setTitle("VisorImg");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
    }

    private void initComponents() {
        JPanel mainContainer = new JPanel();
        mainContainer.setLayout(new BoxLayout(mainContainer, BoxLayout.Y_AXIS));

        labelImg = new JLabel("Selecciona una imagen", SwingConstants.CENTER);
        loadBtn = new JButton("Cargar imagen");

        labelImg.setAlignmentX(Component.CENTER_ALIGNMENT);
        loadBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        mainContainer.add(Box.createVerticalGlue());
        mainContainer.add(labelImg);
        mainContainer.add(Box.createRigidArea(new Dimension(0, 20)));
        mainContainer.add(loadBtn);
        mainContainer.add(Box.createVerticalGlue());

        add(mainContainer, BorderLayout.CENTER);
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
        Image scaledImg = img.getScaledInstance(labelImg.getWidth(), -1, Image.SCALE_SMOOTH);

        labelImg.setIcon(new ImageIcon(scaledImg));
        labelImg.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new App().setVisible(true);
        });
    }
}
