/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.musicallessonapp;



import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import java.util.Map;

/**
 * MusicLessonApp
 * Java Swing application to display lesson costs for musical instruments.
 * Features:
 *  - ComboBoxes for instrument & level
 *  - Submit & Report buttons
 *  - MenuBar with File→Exit and Tools→Submit/Report
 */
public class MusicallessonApp extends JFrame {

    private JComboBox<String> cbInstrument, cbLevel;
    private JButton btnSubmit, btnReport;
    private JLabel lblResult;

    // Data structure: instrument → level → cost
    private final Map<String, Map<String, Integer>> data;

    public MusicallessonApp() {
        super("Music Lesson Cost Application");
        data = createData();
        initUI();
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private Map<String, Map<String, Integer>> createData() {
        Map<String, Map<String, Integer>> map = new HashMap<>();

        // Guitar
        Map<String, Integer> guitar = new HashMap<>();
        guitar.put("Beginner", 150);
        guitar.put("Intermediate", 215);
        guitar.put("Advanced", 130);
        map.put("Guitar", guitar);

        // Piano
        Map<String, Integer> piano = new HashMap<>();
        piano.put("Beginner", 250);
        piano.put("Intermediate", 232);
        piano.put("Advanced", 185);
        map.put("Piano", piano);

        // Violin
        Map<String, Integer> violin = new HashMap<>();
        violin.put("Beginner", 280);
        violin.put("Intermediate", 280);
        violin.put("Advanced", 310);
        map.put("Violin", violin);

        return map;
    }

    private void initUI() {
        cbInstrument = new JComboBox<>(new String[]{"Guitar", "Piano", "Violin"});
        cbLevel = new JComboBox<>(new String[]{"Beginner", "Intermediate", "Advanced"});
        btnSubmit = new JButton("Submit");
        btnReport = new JButton("Average Report");
        lblResult = new JLabel("Select instrument and level, then click Submit.");

        // Layout
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.gridx = 0; gbc.gridy = 0; panel.add(new JLabel("Instrument:"), gbc);
        gbc.gridx = 1; panel.add(cbInstrument, gbc);
        gbc.gridx = 0; gbc.gridy = 1; panel.add(new JLabel("Level:"), gbc);
        gbc.gridx = 1; panel.add(cbLevel, gbc);
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnSubmit);
        buttonPanel.add(btnReport);
        panel.add(buttonPanel, gbc);

        add(panel, BorderLayout.CENTER);
        add(lblResult, BorderLayout.SOUTH);

        // Menu Bar
        JMenuBar bar = new JMenuBar();
        JMenu file = new JMenu("File");
        JMenuItem exit = new JMenuItem("Exit");
        exit.addActionListener(e -> System.exit(0));
        file.add(exit);
        bar.add(file);

        JMenu tools = new JMenu("Tools");
        JMenuItem mSubmit = new JMenuItem("Submit");
        JMenuItem mReport = new JMenuItem("Report");
        mSubmit.addActionListener(e -> showCost());
        mReport.addActionListener(e -> showAverageReport());
        tools.add(mSubmit);
        tools.add(mReport);
        bar.add(tools);
        setJMenuBar(bar);

        // Button actions
        btnSubmit.addActionListener(e -> showCost());
        btnReport.addActionListener(e -> showAverageReport());
    }

    private void showCost() {
        String instrument = (String) cbInstrument.getSelectedItem();
        String level = (String) cbLevel.getSelectedItem();
        int cost = data.get(instrument).get(level);
        lblResult.setText(String.format("%s (%s level) costs R%d per lesson.", instrument, level, cost));
    }

    private void showAverageReport() {
        StringBuilder sb = new StringBuilder("Average cost per level:\n\n");
        String[] levels = {"Beginner", "Intermediate", "Advanced"};

        for (String level : levels) {
            int total = 0;
            for (String instrument : data.keySet()) {
                total += data.get(instrument).get(level);
            }
            double avg = total / 3.0;
            sb.append(String.format("%s: R%.2f\n", level, avg));
        }

        JOptionPane.showMessageDialog(this, sb.toString(), "Lesson Cost Report", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MusicallessonApp().setVisible(true));
    }
}
