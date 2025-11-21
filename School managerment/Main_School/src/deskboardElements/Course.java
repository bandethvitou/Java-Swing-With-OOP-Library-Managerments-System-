package deskboardElements;

import javax.swing.*;
import java.awt.*;

public class Course {
    private JPanel panel;

    public Course() {
        createPage();
    }

    private void createPage() {
        panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                // Gradient background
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
        JLabel title = new JLabel("📖 MY COURSES");
        title.setForeground(new Color(0xCC33FF));
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));

        // Card container (rounded panel)
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Rounded rectangle background
                g2.setColor(new Color(50, 50, 50));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
            }
        };
        card.setOpaque(false);
        card.setLayout(new BorderLayout());
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Course list (more beautiful)
        JTextArea content = new JTextArea(
                "📌  Java Programming\n\n" +
                        "🌐  Web Development\n\n" +
                        "🗄️  Database Design\n\n" +
                        "📱  Mobile Development\n\n" +
                        "☁️  Cloud Fundamentals\n\n" +
                        "🤖  AI & Machine Learning Basics"
        );

        content.setEditable(false);
        content.setOpaque(false);
        content.setForeground(Color.WHITE);
        content.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        content.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(content);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);

        // Modern scroll bar
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        card.add(scrollPane, BorderLayout.CENTER);

        // Add to main panel
        panel.add(title, BorderLayout.NORTH);
        panel.add(card, BorderLayout.CENTER);
    }

    public JPanel getPanel() {
        return panel;
    }
}
