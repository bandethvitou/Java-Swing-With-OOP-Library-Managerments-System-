package deskboardElements;

import javax.swing.*;
import java.awt.*;

public class SchedulePage {
    private JPanel panel;

    public SchedulePage() {
        createPage();
    }

    private void createPage() {

        // Main panel with gradient background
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
        JLabel title = new JLabel("📅 WEEKLY SCHEDULE");
        title.setForeground(new Color(0xCC33FF));
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));

        // Rounded card container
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

        // Better schedule list with icons
        JTextArea content = new JTextArea(
                "📘 Monday       —  Java Programming, 9–11 AM\n\n" +
                        "🌐 Tuesday      —  Web Development, 1–3 PM\n\n" +
                        "🗄️ Wednesday    —  Database Design, 10–12 PM\n\n" +
                        "📱 Thursday     —  Mobile Development, 2–4 PM\n\n" +
                        "🛠️ Friday       —  Project Work, 9–12 PM"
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
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        // Add scroll to card
        card.add(scrollPane, BorderLayout.CENTER);

        // Add components to main panel
        panel.add(title, BorderLayout.NORTH);
        panel.add(card, BorderLayout.CENTER);
    }

    public JPanel getPanel() {
        return panel;
    }
}
