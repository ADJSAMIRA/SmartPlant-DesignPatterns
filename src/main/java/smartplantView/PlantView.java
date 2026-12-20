package smartplantView;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.List;

public class PlantView extends JFrame {
    private JPanel plantsPanel;
    private JButton btnWater, btnPassTime, btnRefillTank;
    private JComboBox<String> comboPlants;

    public PlantView() {
        setTitle("Smart Plant Care Tracker - Irrigation UI");
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(Color.WHITE);

        plantsPanel = new JPanel();
        plantsPanel.setLayout(new BoxLayout(plantsPanel, BoxLayout.Y_AXIS));
        plantsPanel.setBackground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(plantsPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(scrollPane, BorderLayout.CENTER);

        JPanel panelBtns = new JPanel();
        panelBtns.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelBtns.setBackground(Color.WHITE);

        comboPlants = new JComboBox<>();
        comboPlants.setFont(new Font("Arial", Font.BOLD, 14));
        comboPlants.setBackground(Color.WHITE);
        comboPlants.setPreferredSize(new Dimension(170, 35));

        btnWater = new JButton("Arroser Plante");
        btnWater.setFont(new Font("Arial", Font.BOLD, 14));
        btnWater.setBackground(new Color(33, 150, 243));
        btnWater.setForeground(Color.WHITE);
        btnWater.setOpaque(true);
        btnWater.setBorderPainted(false);
        btnWater.setPreferredSize(new Dimension(150, 35));

        btnPassTime = new JButton("Passer le temps");
        btnPassTime.setFont(new Font("Arial", Font.BOLD, 14));
        btnPassTime.setBackground(new Color(255, 152, 0));
        btnPassTime.setForeground(Color.WHITE);
        btnPassTime.setOpaque(true);
        btnPassTime.setBorderPainted(false);
        btnPassTime.setPreferredSize(new Dimension(150, 35));

        btnRefillTank = new JButton("Remplir Réservoir");
        btnRefillTank.setFont(new Font("Arial", Font.BOLD, 14));
        btnRefillTank.setBackground(new Color(76, 175, 80));
        btnRefillTank.setForeground(Color.WHITE);
        btnRefillTank.setOpaque(true);
        btnRefillTank.setBorderPainted(false);
        btnRefillTank.setPreferredSize(new Dimension(160, 35));

        panelBtns.add(comboPlants);
        panelBtns.add(btnWater);
        panelBtns.add(btnPassTime);
        panelBtns.add(btnRefillTank);
        add(panelBtns, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void updateDisplay(String plantsData) {
        plantsPanel.removeAll();
        String[] lines = plantsData.split("\n");
        for (String line : lines) {
            if (line.trim().isEmpty() || line.startsWith("===")) continue;

            JPanel plantCard = new JPanel(new BorderLayout(15, 10));
            plantCard.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(200, 200, 200), 2, true),
                    BorderFactory.createEmptyBorder(15, 15, 15, 15)
            ));
            plantCard.setBackground(new Color(248, 250, 252));
            plantCard.setMaximumSize(new Dimension(800, 120));

            ImageIcon plantIcon = null;
            String imagePath = "";
            String lineLower = line.toLowerCase();

            if (lineLower.contains("cactus")) {
                imagePath = "images/cactus.png";
            } else if (lineLower.contains("fleur") || lineLower.contains("orchidée")) {
                imagePath = "images/fleur.png";
            } else if (lineLower.contains("tank") || lineLower.contains("réservoir")) {
                imagePath = "images/tank.png";
            }

            File imgFile = new File(imagePath);
            if (imgFile.exists()) {
                ImageIcon originalIcon = new ImageIcon(imagePath);
                Image scaledImage = originalIcon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
                plantIcon = new ImageIcon(scaledImage);
            }

            JLabel lblName = new JLabel(line);
            lblName.setFont(new Font("Arial", Font.BOLD, 15));
            lblName.setPreferredSize(new Dimension(500, 50));
            if (plantIcon != null) {
                lblName.setIcon(plantIcon);
            }

            JProgressBar waterBar = new JProgressBar(0, 100);
            waterBar.setStringPainted(true);
            waterBar.setPreferredSize(new Dimension(220, 30));
            waterBar.setFont(new Font("Arial", Font.BOLD, 14));

            try {
                int percentIndex = line.indexOf("Eau à");
                if (percentIndex != -1) {
                    String numStr = line.substring(percentIndex + 6, line.indexOf("%")).trim();
                    int water = Integer.parseInt(numStr);
                    waterBar.setValue(water);

                    if (water <= 30) {
                        waterBar.setForeground(new Color(244, 67, 54));
                    } else {
                        waterBar.setForeground(new Color(33, 150, 243));
                    }
                }
            } catch (Exception ignored) {
            }

            plantCard.add(lblName, BorderLayout.WEST);
            plantCard.add(waterBar, BorderLayout.EAST);
            plantsPanel.add(plantCard);
            plantsPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        }
        plantsPanel.revalidate();
        plantsPanel.repaint();
    }

    public void updatePlantCombo(List<String> plantNames) {
        String currentSelection = (String) comboPlants.getSelectedItem();
        comboPlants.removeAllItems();
        for (String name : plantNames) {
            comboPlants.addItem(name);
        }
        if (currentSelection != null && plantNames.contains(currentSelection)) {
            comboPlants.setSelectedItem(currentSelection);
        }
    }

    public String getSelectedPlantName() {
        return (String) comboPlants.getSelectedItem();
    }

    public void appendMessage(String text) {
        JOptionPane.showMessageDialog(this, text, "Notification", JOptionPane.INFORMATION_MESSAGE);
    }

    public void addWaterListener(ActionListener listenForWaterBtn) {
        btnWater.addActionListener(listenForWaterBtn);
    }

    public void addPassTimeListener(ActionListener listenForPassTime) {
        btnPassTime.addActionListener(listenForPassTime);
    }

    public void addRefillListener(ActionListener listenForRefill) {
        btnRefillTank.addActionListener(listenForRefill);
    }
}