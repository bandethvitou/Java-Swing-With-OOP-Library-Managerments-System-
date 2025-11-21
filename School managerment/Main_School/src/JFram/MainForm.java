package JFram;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainForm extends JFrame {
    private JLabel label1, label2, label3;
    private JTextField jtxtField1, jtxtField2;
    private JButton button;
    private JPanel panel1, mainPanel;

    public MainForm() {
        setTitle("School Management System - Login");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(0x2D2D2D));

        // Header Panel (matches dashboard)
        panel1 = new JPanel();
        panel1.setBackground(new Color(0x1A1A1A));
        panel1.setPreferredSize(new Dimension(100, 80));
        panel1.setLayout(new BorderLayout());

        JLabel headerLabel = new JLabel("SCHOOL MANAGEMENT SYSTEM");
        headerLabel.setForeground(Color.WHITE);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 28));
        headerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel1.add(headerLabel, BorderLayout.CENTER);

        // Main Content Panel
        mainPanel = new JPanel();
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBackground(new Color(0x2D2D2D));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Login Card
        JPanel loginCard = new JPanel();
        loginCard.setLayout(new GridBagLayout());
        loginCard.setBackground(new Color(0x1A1A1A));
        loginCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0xCC33FF), 2),
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        ));
        loginCard.setPreferredSize(new Dimension(400, 450));

        GridBagConstraints cardGbc = new GridBagConstraints();
        cardGbc.insets = new Insets(15, 15, 15, 15);
        cardGbc.fill = GridBagConstraints.HORIZONTAL;

        // Welcome Label
        label3 = new JLabel("Welcome Back!");
        label3.setForeground(Color.WHITE);
        label3.setFont(new Font("Arial", Font.BOLD, 24));
        label3.setHorizontalAlignment(SwingConstants.CENTER);
        cardGbc.gridwidth = 2;
        cardGbc.gridx = 0;
        cardGbc.gridy = 0;
        loginCard.add(label3, cardGbc);

        // Username
        label1 = new JLabel("Username");
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("Arial", Font.BOLD, 14));
        cardGbc.gridwidth = 2;
        cardGbc.gridy = 1;
        loginCard.add(label1, cardGbc);

        jtxtField1 = new JTextField();
        jtxtField1.setPreferredSize(new Dimension(300, 40));
        jtxtField1.setFont(new Font("Arial", Font.PLAIN, 14));
        jtxtField1.setBackground(new Color(0x2D2D2D));
        jtxtField1.setForeground(Color.WHITE);
        jtxtField1.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0xCC33FF), 1),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        cardGbc.gridy = 2;
        loginCard.add(jtxtField1, cardGbc);

        // Password
        label2 = new JLabel("Password");
        label2.setForeground(Color.WHITE);
        label2.setFont(new Font("Arial", Font.BOLD, 14));
        cardGbc.gridy = 3;
        loginCard.add(label2, cardGbc);

        jtxtField2 = new JTextField();
        jtxtField2.setPreferredSize(new Dimension(300, 40));
        jtxtField2.setFont(new Font("Arial", Font.PLAIN, 14));
        jtxtField2.setBackground(new Color(0x2D2D2D));
        jtxtField2.setForeground(Color.WHITE);
        jtxtField2.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0xCC33FF), 1),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        cardGbc.gridy = 4;
        loginCard.add(jtxtField2, cardGbc);

        // Login Button
        button = new JButton("Login Now");
        button.setPreferredSize(new Dimension(300, 45));
        button.setBackground(new Color(0xCC33FF));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        button.setFocusPainted(false);
        cardGbc.gridy = 5;
        loginCard.add(button, cardGbc);

        button.addActionListener(e -> {
            String username = jtxtField1.getText();
            String password = jtxtField2.getText();

            if (username.equals("bandethvitou") && password.equals("12345")) {
                JOptionPane.showMessageDialog(this, "Login successful! Welcome " + username);
                dispose();
                new DashboardForm(username);
            } else {
                JOptionPane.showMessageDialog(this, "Invalid username or password!");
                jtxtField1.setText("");
                jtxtField2.setText("");
            }
        });

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(0xAA22DD));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(0xCC33FF));
            }
        });


        mainPanel.add(loginCard);


        add(panel1, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);

        setVisible(true);
    }

}