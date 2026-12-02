package labs4;

import javax.swing.*;
import java.awt.*;

public class Gui extends JPanel {

    private final int WIDTH = 800;
    private final int HEIGHT = 800;

    public Gui() {
        JFrame frame = new JFrame();
        frame.setTitle("Calculating PI");
        frame.setSize(WIDTH, HEIGHT + 40);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.add(this);

        frame.setVisible(true);
    }

    public void drawPoint(float x, float y, Color color) {
        Graphics2D g2d = (Graphics2D) this.getGraphics();

        int interpolatedX = (int) (x * WIDTH / 2 + WIDTH / 2.);
        int interpolatedY = (int) (y * HEIGHT / 2 + HEIGHT / 2.);


        g2d.setColor(color);
        g2d.fillOval(interpolatedX - 5, interpolatedY - 5, 10, 10);
    }
}
