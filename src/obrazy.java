import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;

public class obrazy {
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            new frame();
        });
    }
}

class ObrazPanel extends JPanel {
    private BufferedImage image;

    public ObrazPanel() {
        super();
        try {

            File imageFile = new File("java.jpg");
            image = ImageIO.read(imageFile);


        } catch (IOException e) {
            System.err.println("Błąd odczytu obrazka");
            e.printStackTrace();
        }

        if (image != null) {
            Dimension dimension = new Dimension(image.getWidth(), image.getHeight());
            setPreferredSize(dimension);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        if (image != null) {
            g2d.drawImage(image, 0, 0, this);
        }
    }
}

class frame extends JFrame {
    public frame() {
        super("Program obrazkowy");
        JPanel obrazPanel = new ObrazPanel();
        add(obrazPanel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setVisible(true);
    }
}
