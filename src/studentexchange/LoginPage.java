package studentexchange;

import javax.swing.*;
import java.awt.*;

public class WelcomePage extends JFrame {

    private final Color midnightBlue = new Color(23, 43, 77);
    private final Color ivory = new Color(244, 235, 221);
    private final Color champagneGold = new Color(197, 166, 106);

    private JLabel slogan;
    private Timer animationTimer;

    private float opacity = 0f;
    private int verticalPosition = 25;

    public WelcomePage() {

        setTitle("Student Exchange System");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setBackground(midnightBlue);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.add(Box.createVerticalGlue());

        JLabel title = new JLabel("STUDENT EXCHANGE SYSTEM");
        title.setFont(new Font("Serif", Font.BOLD, 34));
        title.setForeground(ivory);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        slogan = new JLabel("Connect, Learn & Grow Together") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();

                g2.setComposite(AlphaComposite.getInstance(
                        AlphaComposite.SRC_OVER, opacity));

                g2.setColor(champagneGold);
                g2.setFont(getFont());

                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;

                g2.drawString(getText(), x, verticalPosition);

                g2.dispose();
            }
        };

        slogan.setFont(new Font("SansSerif", Font.BOLD, 21));
        slogan.setPreferredSize(new Dimension(650, 65));
        slogan.setMaximumSize(new Dimension(650, 65));
        slogan.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton startButton = new JButton("GET STARTED");
        startButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        startButton.setBackground(champagneGold);
        startButton.setForeground(midnightBlue);
        startButton.setFocusPainted(false);
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        startButton.addActionListener(e -> {
            new LoginPage();
            dispose();
        });

        panel.add(title);
        panel.add(Box.createVerticalStrut(25));
        panel.add(slogan);
        panel.add(Box.createVerticalStrut(25));
        panel.add(startButton);

        panel.add(Box.createVerticalGlue());

        add(panel);

        setVisible(true);

        startAnimation();
    }

    private void startAnimation() {

        animationTimer = new Timer(35, e -> {

            if (opacity < 1f) {
                opacity = Math.min(1f, opacity + 0.04f);
            }

            if (verticalPosition > 40) {
                verticalPosition--;
            }

            slogan.repaint();

            if (opacity >= 1f && verticalPosition <= 40) {
                animationTimer.stop();
            }
        });

        animationTimer.start();
    }
}