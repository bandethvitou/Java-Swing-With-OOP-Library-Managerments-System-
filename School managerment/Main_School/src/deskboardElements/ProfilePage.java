package deskboardElements;

import javax.swing.*;
import java.awt.*;

public class ProfilePage {
    private JPanel panel;

    public ProfilePage() {
        createPage();
    }

    private void createPage() {

        // Gradient background
        panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;

                GradientPaint gradient = new GradientPaint(
                        0, 0, new Color(45, 45, 45),
                        0, getHeight(), new Color(25, 25, 25)
                );
                g2.setPaint(gradient);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Title
        JLabel title = new JLabel("👤 STUDENT PROFILE");
        title.setForeground(new Color(0xCC33FF));
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));

        // Profile Card
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(new Color(50, 50, 50));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
            }
        };
        card.setOpaque(false);
        card.setLayout(new BorderLayout());
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Profile Picture (Circle)
        JLabel profilePic = new JLabel("Student");
        profilePic.setHorizontalAlignment(SwingConstants.CENTER);
        profilePic.setForeground(Color.WHITE);
        profilePic.setFont(new Font("Segoe UI", Font.BOLD, 18));
        profilePic.setPreferredSize(new Dimension(120, 120));

        // Make the label round
        profilePic.setOpaque(false);
        profilePic = new JLabel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(new Color(60, 60, 60));
                g2.fillOval(0, 0, getWidth(), getHeight());

                g2.setColor(new Color(0xCC33FF));
                g2.setStroke(new BasicStroke(3));
                g2.drawOval(2, 2, getWidth() - 4, getHeight() - 4);

                super.paintComponent(g);
            }
        };
        profilePic.setPreferredSize(new Dimension(140, 140));

        // Actually show student name inside circle
        JLabel profileName = new JLabel("👤");
        profileName.setHorizontalAlignment(SwingConstants.CENTER);
        profileName.setForeground(Color.WHITE);
        profileName.setFont(new Font("Segoe UI", Font.BOLD, 50));
        profilePic.setLayout(new BorderLayout());
        profilePic.add(profileName);

        // Profile Details
        JTextArea details = new JTextArea(
                "📛 Name: Student Name\n\n" +
                        "📧 Email: student@school.edu\n\n" +
                        "🆔 Student ID: S12345\n\n" +
                        "🏫 Department: Computer Science\n\n" +
                        "📅 Year: 2024\n"
        );
        details.setEditable(false);
        details.setOpaque(false);
        details.setForeground(Color.WHITE);
        details.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        details.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 10));
        details.setLineWrap(true);
        details.setWrapStyleWord(true);

        // Layout
        JPanel topCenter = new JPanel(new BorderLayout());
        topCenter.setOpaque(false);
        topCenter.add(profilePic, BorderLayout.NORTH);
        topCenter.add(details, BorderLayout.CENTER);

        card.add(topCenter, BorderLayout.CENTER);

        // Add to main panel
        panel.add(title, BorderLayout.NORTH);
        panel.add(card, BorderLayout.CENTER);
    }

    public JPanel getPanel() {
        return panel;
    }
}
