package JFram;

import deskboardElements.*;

import javax.swing.*;
import java.awt.*;
import javax.swing.border.EmptyBorder;

public class DashboardForm extends JFrame {
    private JPanel sidebarPanel, headerPanel, cardPanel;
    private JLabel welcomeLabel;
    private CardLayout cardLayout;

    public DashboardForm(String username) {
        setTitle("School Management System - Student Portal");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(0x2D2D2D));

        createHeader(username);
        createSidebar();
        createContentPanel();

        setVisible(true);
    }

    private void createHeader(String username) {
        headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(0x3D3D3D));
        headerPanel.setPreferredSize(new Dimension(getWidth(), 60));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        welcomeLabel = new JLabel("Welcome, " + username + "!");
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18));

        JLabel titleLabel = new JLabel("Student Portal", SwingConstants.CENTER);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));

        headerPanel.add(welcomeLabel, BorderLayout.WEST);
        headerPanel.add(titleLabel, BorderLayout.CENTER);

        add(headerPanel, BorderLayout.NORTH);
    }

    private void createSidebar() {
        sidebarPanel = new JPanel();
        sidebarPanel.setBackground(new Color(0x252525));
        sidebarPanel.setPreferredSize(new Dimension(250, getHeight()));
        sidebarPanel.setLayout(new BoxLayout(sidebarPanel, BoxLayout.Y_AXIS));
        sidebarPanel.setBorder(new EmptyBorder(20, 10, 20, 10));

        // Add logo/header
        JLabel logoLabel = new JLabel("School System");
        logoLabel.setForeground(Color.WHITE);
        logoLabel.setFont(new Font("Arial", Font.BOLD, 16));
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebarPanel.add(logoLabel);
        sidebarPanel.add(Box.createRigidArea(new Dimension(0, 30)));

        // Menu items
        String[] menuItems = {
                "DASHBOARD", "MY COURSES", "SCHEDULE", "GRADES",
                "ASSIGNMENTS", "DISCUSSION", "PROFILE", "LOGOUT"
        };

        for (String item : menuItems) {
            JButton menuButton = createMenuButton(item);
            sidebarPanel.add(menuButton);
            sidebarPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        }

        sidebarPanel.add(Box.createVerticalGlue());
        add(sidebarPanel, BorderLayout.WEST);
    }

    private JButton createMenuButton(String text) {
        JButton button = new JButton(text);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(200, 40));
        button.setPreferredSize(new Dimension(200, 40));
        button.setBackground(new Color(0x3D3D3D));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0x555555)),
                BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover effects
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(0x4D4D4D));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(0x3D3D3D));
            }
        });

        button.addActionListener(e -> handleMenuClick(text));

        return button;
    }

    private void createContentPanel() {
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);
        cardPanel.setBackground(new Color(0x2D2D2D));

        try {
            // Create and add all pages
            cardPanel.add(new DeshboardForminElement().getPanel(), "DASHBOARD");
            cardPanel.add(new Course().getPanel(), "COURSES");
            cardPanel.add(new SchedulePage().getPanel(), "SCHEDULE");
            cardPanel.add(new GradesPage().getPanel(), "GRADES");
            cardPanel.add(new AssignmentsPage().getPanel(), "ASSIGNMENTS");
            cardPanel.add(new DiscussionPage().getPanel(), "DISCUSSION");
            cardPanel.add(new ProfilePage().getPanel(), "PROFILE");
        } catch (Exception e) {
            // Fallback if pages aren't implemented yet
            cardPanel.add(createPlaceholderPanel("Dashboard Content"), "DASHBOARD");
            cardPanel.add(createPlaceholderPanel("Courses Content"), "COURSES");
            cardPanel.add(createPlaceholderPanel("Schedule Content"), "SCHEDULE");
            cardPanel.add(createPlaceholderPanel("Grades Content"), "GRADES");
            cardPanel.add(createPlaceholderPanel("Assignments Content"), "ASSIGNMENTS");
            cardPanel.add(createPlaceholderPanel("Discussion Content"), "DISCUSSION");
            cardPanel.add(createPlaceholderPanel("Profile Content"), "PROFILE");
        }

        add(cardPanel, BorderLayout.CENTER);
        cardLayout.show(cardPanel, "DASHBOARD");
    }

    private JPanel createPlaceholderPanel(String text) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(0x2D2D2D));

        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.BOLD, 24));

        panel.add(label, BorderLayout.CENTER);
        return panel;
    }

    private void handleMenuClick(String menuItem) {
        String cleanItem = menuItem.replaceAll("[^\\x00-\\x7F]", "").trim();

        switch (cleanItem) {
            case "DASHBOARD":
                cardLayout.show(cardPanel, "DASHBOARD");
                break;
            case "MY COURSES":
                cardLayout.show(cardPanel, "COURSES");
                break;
            case "SCHEDULE":
                cardLayout.show(cardPanel, "SCHEDULE");
                break;
            case "GRADES":
                cardLayout.show(cardPanel, "GRADES");
                break;
            case "ASSIGNMENTS":
                cardLayout.show(cardPanel, "ASSIGNMENTS");
                break;
            case "DISCUSSION":
                cardLayout.show(cardPanel, "DISCUSSION");
                break;
            case "PROFILE":
                cardLayout.show(cardPanel, "PROFILE");
                break;
            case "LOGOUT":
                int confirm = JOptionPane.showConfirmDialog(this,
                        "Are you sure you want to logout?", "Logout",
                        JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    dispose();
                    // Call MainForm from JFram package
                    new MainForm();
                }
                break;
        }
    }

    // Method to get panel for card layout (if this class is used as a page)
    public JPanel getPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(0x2D2D2D));

        JLabel label = new JLabel("Dashboard Main Page", SwingConstants.CENTER);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.BOLD, 24));

        panel.add(label, BorderLayout.CENTER);
        return panel;
    }

    public static void main(String[] args) {
        // Test the dashboard
        SwingUtilities.invokeLater(() -> new DashboardForm("Test Student"));
    }
}