package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class MainFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private InputPanel inputPanel;
    private DisplayPanel displayPanel;
    
    public MainFrame() {
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("Student Report Card Generator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        
        // Create CardLayout for switching between panels
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        // Create panels
        inputPanel = new InputPanel();
        displayPanel = new DisplayPanel();
        
        // Add panels to card layout
        mainPanel.add(inputPanel, "INPUT");
        mainPanel.add(displayPanel, "DISPLAY");
        
        // Set up navigation
        setupNavigation();
        
        add(mainPanel);
        setVisible(true);
    }
    
    private void setupNavigation() {
        // InputPanel to DisplayPanel
        inputPanel.setGenerateListener(new ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                displayPanel.displayReportCard(inputPanel.generateReportCard());
                cardLayout.show(mainPanel, "DISPLAY");
            }
        });
        
        // DisplayPanel to InputPanel
        displayPanel.setBackListener(new ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                cardLayout.show(mainPanel, "INPUT");
            }
        });

        displayPanel.setNewStudentListener(new ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                inputPanel.clearForm();
                cardLayout.show(mainPanel, "INPUT");
            }
        });
    }
}