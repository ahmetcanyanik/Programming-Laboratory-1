
package moveball;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MoveBallPanel extends JPanel {
    
    int x, y;
    int targetX, targetY;
    int radius = 20;
    int step = 4;
    
    boolean started = false;
    boolean hasTarget = false;
    
    Timer timer;

    public MoveBallPanel() {
        timer = new Timer(15, e -> {
            if (x < targetX) {
                if (targetX - x <= step) {
                    x = targetX;
                } else {
                    x += step;
                }
            } else if (x > targetX) {
                if (x - targetX <= step) {
                    x = targetX;
                } else {
                    x -= step;
                }
            }

            if (y < targetY) {
                if (targetY - y <= step) {
                    y = targetY;
                } else {
                    y += step;
                }
            } else if (y > targetY) {
                if (y - targetY <= step) {
                    y = targetY;
                } else {
                    y -= step;
                }
            }

            if (x == targetX && y == targetY) {
                timer.stop();
            }

            repaint();
        });

        addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                targetX = e.getX();
                targetY = e.getY();
                hasTarget = true;
                timer.start();
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (!started) {
            x = getWidth() / 2;
            y = getHeight() / 2;
            started = true;
        }

        if (hasTarget) {
            g.setColor(Color.RED);
            g.fillOval(targetX - 5, targetY - 5, 10, 10);
        }

        g.setColor(Color.BLUE);
        g.fillOval(x - radius, y - radius, radius * 2, radius * 2);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Move a Ball");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.add(new MoveBallPanel());
        frame.setVisible(true);
    }
}
