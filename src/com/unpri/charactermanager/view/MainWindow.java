
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class MainWindow extends JFrame {

    // Konstanta batas mini challenge.
    // Karakter dengan level >= 5 akan diberi penekanan visual.
    private static final int HIGH_LEVEL_THRESHOLD = 5;

    private final List<Character> characterList;

    public MainWindow(List<Character> characterList) {
        super("Character Manager - Sprint 4");

        if (characterList == null) {
            this.characterList = new ArrayList<>();
        } else {
            this.characterList = new ArrayList<>(characterList);
        }

        initComponents();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Ukuran jendela mengikuti preferred size komponennya.
        pack();
        setMinimumSize(new Dimension(520, 400));
    }

    private void initComponents() {

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(AppTheme.BACKGROUND_COLOR);
        mainPanel.setBorder(AppTheme.MAIN_BORDER);

        JLabel titleLabel = new JLabel("CHARACTER MANAGER");
        titleLabel.setFont(AppTheme.TITLE_FONT);
        titleLabel.setForeground(AppTheme.TEXT_COLOR);

        JLabel subtitleLabel = new JLabel(
                "Daftar karakter dan informasi level"
        );
        subtitleLabel.setFont(AppTheme.BODY_FONT);
        subtitleLabel.setForeground(AppTheme.TEXT_COLOR);

        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(
                headerPanel, BoxLayout.Y_AXIS
        ));
        headerPanel.setBackground(AppTheme.BACKGROUND_COLOR);
        headerPanel.add(titleLabel);
        headerPanel.add(Box.createVerticalStrut(5));
        headerPanel.add(subtitleLabel);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        JPanel cardsPanel = new JPanel();
        cardsPanel.setLayout(new BoxLayout(
                cardsPanel, BoxLayout.Y_AXIS
        ));
        cardsPanel.setBackground(AppTheme.BACKGROUND_COLOR);

        int totalLevel = 0;

        for (Character character : characterList) {

            JPanel card = createCharacterCard(character);
            cardsPanel.add(card);
            cardsPanel.add(Box.createVerticalStrut(10));

            totalLevel += character.getLevel();
        }

        JScrollPane scrollPane = new JScrollPane(cardsPanel);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(
                AppTheme.BACKGROUND_COLOR
        );

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        double averageLevel = characterList.isEmpty()
                ? 0.0
                : (double) totalLevel / characterList.size();

        JLabel summaryLabel = new JLabel(
                String.format(
                        "Total karakter: %d | Rata-rata level: %.2f",
                        characterList.size(),
                        averageLevel
                )
        );

        summaryLabel.setFont(AppTheme.EMPHASIS_FONT);
        summaryLabel.setForeground(AppTheme.TEXT_COLOR);
        summaryLabel.setBorder(
                BorderFactory.createEmptyBorder(10, 0, 0, 0)
        );

        mainPanel.add(summaryLabel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    private JPanel createCharacterCard(Character character) {

        JPanel card = new JPanel(new BorderLayout(10, 5));

        // Warna dan border diambil dari AppTheme.
        card.setBackground(AppTheme.colorFor(character.getType()));
        card.setBorder(AppTheme.borderFor(character.getType()));

        // Penting: JPanel harus opaque agar background terlihat.
        card.setOpaque(true);

        JLabel nameLabel = new JLabel(character.getName());
        nameLabel.setFont(AppTheme.EMPHASIS_FONT);
        nameLabel.setForeground(AppTheme.TEXT_COLOR);

        JLabel detailLabel = new JLabel(
                "Role: " + character.getType()
                + " | Level: " + character.getLevel()
        );
        detailLabel.setFont(AppTheme.BODY_FONT);
        detailLabel.setForeground(AppTheme.TEXT_COLOR);

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(
                textPanel, BoxLayout.Y_AXIS
        ));
        textPanel.setBackground(
                AppTheme.colorFor(character.getType())
        );
        textPanel.setOpaque(true);

        textPanel.add(nameLabel);
        textPanel.add(Box.createVerticalStrut(5));
        textPanel.add(detailLabel);

        // Properti tambahan 1: tooltip informasi karakter.
        card.setToolTipText(
                "Nama: " + character.getName()
                + " | Role: " + character.getType()
                + " | Level: " + character.getLevel()
        );

        // Properti tambahan 2: karakter level 1 dibuat nonaktif.
        card.setEnabled(character.getLevel() != 1);

        // Mini challenge: level minimal 5 diberi warna emas dan bold.
        if (character.getLevel() >= HIGH_LEVEL_THRESHOLD) {
            nameLabel.setForeground(AppTheme.GOLD_COLOR);
            nameLabel.setFont(AppTheme.HIGH_LEVEL_FONT);
            nameLabel.setToolTipText(
                    "High Level Character!"
            );
        }

        card.add(textPanel, BorderLayout.CENTER);

        return card;
    }
}
