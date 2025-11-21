package deskboardElements;

import javax.swing.*;
import java.awt.*;

public class AssignmentsPage {
    private JPanel panel;

    public AssignmentsPage() {
        createPage();
    }

    private void createPage() {
        panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(0x2D2D2D));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("📝 ASSIGNMENTS");
        title.setForeground(new Color(0xCC33FF));
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        JTextArea content = new JTextArea("Your assignments:\n\nPending:\n- Java Project (Due: Mar 15)\n- Web Dev Assignment (Due: Mar 20)\n\nCompleted:\n- Database Design Quiz\n- Mobile App Proposal");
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