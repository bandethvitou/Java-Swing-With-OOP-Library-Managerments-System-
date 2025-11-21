package deskboardElements;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.HashMap;
import java.util.Map;

public class DeshboardForminElement {
    private JPanel panel;
    private Map<String, LanguageInfo> languages;

    public DeshboardForminElement() {
        initializeLanguages();
        createPage();
    }

    private void initializeLanguages() {
        languages = new HashMap<>();

        // 1. Java
        languages.put("Java", new LanguageInfo(
                "Java", "☕", "1995", "James Gosling", "Oracle",
                "Object-oriented, platform-independent, robust",
                "Web apps, Android, Enterprise, Big Data",
                "Spring Boot, Hibernate, Maven, JUnit",
                "• Platform independence via JVM\n• Memory management\n• Huge ecosystem",
                "• Verbose syntax\n• Slower startup",
                "• Higher memory consumption"
        ));

        // 2. C++
        languages.put("C++", new LanguageInfo(
                "C++", "⚡", "1985", "Bjarne Stroustrup", "ISO",
                "High-performance, multi-paradigm",
                "Games, OS, Embedded, Trading systems",
                "STL, Boost, Qt, OpenGL",
                "• Very fast\n• Low-level access",
                "• Powerful but complex",
                "• Manual memory management prone to leaks"
        ));

        // 3. Python
        languages.put("Python", new LanguageInfo(
                "Python", "🐍", "1991", "Guido van Rossum", "Python Software Foundation",
                "Interpreted, easy, dynamic",
                "AI, ML, Web, Automation, Data",
                "Django, Flask, NumPy, Pandas, TensorFlow",
                "• Simple syntax, huge libraries\n• Great for beginners",
                "• Slower execution\n• GIL limits concurrency",
                "• Higher memory usage"
        ));

        // 4. JavaScript
        languages.put("JavaScript", new LanguageInfo(
                "JavaScript", "🟨", "1995", "Brendan Eich", "ECMA",
                "Interpreted, event-driven, prototype-based",
                "Web dev, servers, mobile apps",
                "React, Vue, Angular, Node.js",
                "• Runs in all browsers\n• Massive ecosystem",
                "• Can be inconsistent",
                "• Async complexity for beginners"
        ));

        // 5. PHP
        languages.put("PHP", new LanguageInfo(
                "PHP", "🐘", "1995", "Rasmus Lerdorf", "PHP Group",
                "Server-side scripting",
                "Websites, CMS platforms, APIs",
                "Laravel, Symfony, WordPress",
                "• Easy to deploy\n• Great for web servers",
                "• Older versions had security issues",
                "• Can be inconsistent in design"
        ));

        // 6. C#
        languages.put("C#", new LanguageInfo(
                "C#", "🔷", "2000", "Anders Hejlsberg", "Microsoft",
                "Object-oriented, modern, compiled",
                "Games, desktop apps, enterprise apps",
                ".NET, ASP.NET, Unity",
                "• Powerful and clean\n• Great tooling",
                "• Windows dependency (mostly)",
                "• Larger runtime footprint"
        ));

        // 7. Ruby
        languages.put("Ruby", new LanguageInfo(
                "Ruby", "💎", "1995", "Yukihiro Matsumoto", "Ruby Community",
                "Elegant, interpreted, dynamic",
                "Web apps, scripting, DevOps",
                "Rails, Sinatra",
                "• Very readable\n• Rapid development",
                "• Slower execution",
                "• Less popular today"
        ));

        // 8. Kotlin
        languages.put("Kotlin", new LanguageInfo(
                "Kotlin", "🟪", "2011", "JetBrains", "JetBrains",
                "Modern, concise, JVM-based",
                "Android apps, server-side apps",
                "Ktor, Jetpack Compose",
                "• Concise and expressive\n• 100% Java compatible",
                "• Slower compilation at times",
                "• Smaller ecosystem than Java"
        ));

        // 9. Swift
        languages.put("Swift", new LanguageInfo(
                "Swift", "🟧", "2014", "Apple", "Apple",
                "Fast, modern, safe",
                "iOS apps, macOS apps",
                "SwiftUI, UIKit",
                "• Very fast\n• Modern syntax",
                "• Apple ecosystem only",
                "• Frequent language updates"
        ));

        // 10. Go (Golang)
        languages.put("Go", new LanguageInfo(
                "Go", "🐹", "2009", "Robert Griesemer / Rob Pike / Ken Thompson", "Google",
                "Compiled, simple, concurrent",
                "Servers, cloud systems, DevOps tools",
                "Gin, Go Modules, gRPC",
                "• Very fast\n• Built-in concurrency (goroutines)",
                "• Limited generics (improving)",
                "• Smaller ecosystem than Java/Python"
        ));
    }



    private void createPage() {
        panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(0x1E1E1E));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel header = createHeader("💻 Programming Languages Hub");

        JPanel cardsPanel = createLanguageCards();
        JScrollPane scrollPane = new JScrollPane(cardsPanel);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setOpaque(false);

        panel.add(header, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
    }

    private JLabel createHeader(String text) {
        JLabel header = new JLabel(text);
        header.setForeground(new Color(0x00D4FF));
        header.setFont(new Font("Arial", Font.BOLD, 32));
        header.setHorizontalAlignment(SwingConstants.CENTER);
        return header;
    }

    private JPanel createLanguageCards() {
        JPanel cardsPanel = new JPanel(new GridLayout(0, 2, 20, 20));
        cardsPanel.setOpaque(false);

        for (LanguageInfo lang : languages.values()) {
            cardsPanel.add(createLanguageCard(lang));
        }
        return cardsPanel;
    }

    private JPanel createLanguageCard(LanguageInfo lang) {
        JPanel card = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                GradientPaint gradient = new GradientPaint(
                        0, 0, new Color(0x2D2D2D),
                        getWidth(), getHeight(), new Color(0x1A1A2E)
                );
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);

                g2d.setColor(new Color(0x00D4FF));
                g2d.setStroke(new BasicStroke(2));
                g2d.drawRoundRect(1, 1, getWidth() - 2, getHeight() - 2, 25, 25);
            }
        };

        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        card.setOpaque(false);

        card.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                showLanguageDetails(lang);
            }
        });

        JLabel icon = new JLabel(lang.icon + " " + lang.name);
        icon.setForeground(new Color(0x00D4FF));
        icon.setFont(new Font("Arial", Font.BOLD, 18));

        JTextArea shortText = new JTextArea(
                "Creator: " + lang.creator + "\nType: " + lang.type + "\nUse: " + lang.useCases
        );
        shortText.setEditable(false);
        shortText.setOpaque(false);
        shortText.setForeground(Color.WHITE);

        card.add(icon, BorderLayout.NORTH);
        card.add(shortText, BorderLayout.CENTER);

        return card;
    }

    private void showLanguageDetails(LanguageInfo lang) {
        JOptionPane.showMessageDialog(null,
                "Name: " + lang.name +
                        "\nCreator: " + lang.creator +
                        "\nUse Cases: " + lang.useCases +
                        "\nFrameworks: " + lang.frameworks +
                        "\n\nFeatures:\n" + lang.features,
                "Language Details",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public JPanel getPanel() {
        return panel;
    }

    // Fixed LanguageInfo class
    public static class LanguageInfo {
        String name, icon, year, creator, maintainer, type, useCases, frameworks, features, pros, cons;

        public LanguageInfo(String name, String icon, String year, String creator, String maintainer,
                            String type, String useCases, String frameworks, String features,
                            String pros, String cons) {

            this.name = name;
            this.icon = icon;
            this.year = year;
            this.creator = creator;
            this.maintainer = maintainer;
            this.type = type;
            this.useCases = useCases;
            this.frameworks = frameworks;
            this.features = features;
            this.pros = pros;
            this.cons = cons;
        }
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("Dashboard");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(1200, 800);
        f.add(new DeshboardForminElement().getPanel());
        f.setVisible(true);
    }
}
