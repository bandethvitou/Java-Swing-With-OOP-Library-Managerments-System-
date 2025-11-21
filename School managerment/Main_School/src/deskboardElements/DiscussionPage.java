package deskboardElements;

import javax.swing.*;
import java.awt.*;

public class DiscussionPage {
    private JPanel panel;

    public DiscussionPage() {
        createPage();
    }

    private void createPage() {
        panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(0x2D2D2D));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("💬 DISCUSSION");
        title.setForeground(new Color(0xCC33FF));
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        JTextArea content = new JTextArea("Discussion Forum:\n\nRecent topics:\n• Java OOP Concepts Help\n• Web Dev Project Ideas\n• Database Design Best Practices\n• Mobile App Development Tips");
        content.setEditable(false);
        content.setBackground(new Color(0x2D2D2D));
        content.setForeground(Color.WHITE);
        content.setFont(new Font("Arial", Font.PLAIN, 16));

        panel.add(title, BorderLayout.NORTH);
        panel.add(new JScrollPane(content), BorderLayout.CENTER);
    }

    public JPanel getPanel() {
        return panel;
    }
}