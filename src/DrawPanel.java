
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.*;

public class DrawPanel extends JPanel {

    private BufferedImage volvoImage;
    private BufferedImage saabImage;

    private List<Car> cars = new ArrayList<>();

    public DrawPanel(int x, int y) {

        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(x, y));
        this.setBackground(Color.green);

        try {
            volvoImage = ImageIO.read(
                    DrawPanel.class.getResourceAsStream("pics/Volvo240.jpg"));

            saabImage = ImageIO.read(
                    DrawPanel.class.getResourceAsStream("pics/Saab95.jpg"));

        } catch (IOException ex) {
            System.err.println("Failed to load vehicle images: " + ex.getMessage());
        }
    }

    // Receive the cars that should be displayed
    public void setCars(List<Car> cars) {
        this.cars = new ArrayList<>(cars);
        repaint();
    }

    // Get the maximum available horizontal position
    public int getMaxX() {

        int maxImageWidth = 0;

        if (volvoImage != null) {
            maxImageWidth = Math.max(maxImageWidth, volvoImage.getWidth());
        }

        if (saabImage != null) {
            maxImageWidth = Math.max(maxImageWidth, saabImage.getWidth());
        }

        return Math.max(0, getWidth() - maxImageWidth);
    }

    // Get the maximum available vertical position
    public int getMaxY() {

        int maxImageHeight = 0;

        if (volvoImage != null) {
            maxImageHeight = Math.max(maxImageHeight, volvoImage.getHeight());
        }

        if (saabImage != null) {
            maxImageHeight = Math.max(maxImageHeight, saabImage.getHeight());
        }

        return Math.max(0, getHeight() - maxImageHeight);
    }

    // Draw all cars
    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        for (Car car : cars) {

            int x = (int) Math.round(car.getX());
            int y = (int) Math.round(car.getY());

            BufferedImage image = null;

            if (car.getModelName().equals("Volvo240")) {
                image = volvoImage;

            } else if (car.getModelName().equals("Saab95")) {
                image = saabImage;
            }

            if (image != null) {
                g.drawImage(image, x, y, null);
            }
        }
    }
}
