package gui;

import model.ReportCard;
import service.FileManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.io.File;

public class DisplayPanel extends JPanel {
    private JTextArea reportArea;
    private JButton backButton;
    private JButton saveButton;
    private JButton newStudentButton;
    private ActionListener backListener;
    private ActionListener newStudentListener;
    private ReportCard currentReportCard;
    
    public DisplayPanel() {
        initializeUI();
    }
    
    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title
        JLabel titleLabel = new JLabel("Generated Report Card", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(0, 100, 0));
        add(titleLabel, BorderLayout.NORTH);
        
        // Report area
        reportArea = new JTextArea();
        reportArea.setFont(new Font("Courier New", Font.PLAIN, 14));
        reportArea.setEditable(false);
        reportArea.setBackground(Color.WHITE);
        
        JScrollPane scrollPane = new JScrollPane(reportArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Report Card"));
        add(scrollPane, BorderLayout.CENTER);
        
        // Buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        backButton = new JButton("Back to Input");
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                if (backListener != null) {
                    backListener.actionPerformed(e);
                }
            }
        });
        
        saveButton = new JButton("Save Report Card");
        saveButton.setBackground(new Color(0, 100, 0));
        saveButton.setForeground(Color.WHITE);
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                saveReportCard();
            }
        });
        
        newStudentButton = new JButton("New Student");
        newStudentButton.setBackground(new Color(70, 130, 180));
        newStudentButton.setForeground(Color.WHITE);
        newStudentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                if (newStudentListener != null) {
                    newStudentListener.actionPerformed(e);
                }
            }
        });
        
        buttonPanel.add(backButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(newStudentButton);
        
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    public void displayReportCard(ReportCard reportCard) {
        if (reportCard != null) {
            this.currentReportCard = reportCard;
            reportArea.setText(reportCard.generateReport());
            reportArea.setCaretPosition(0); // Scroll to top
        }
    }
    
    private void saveReportCard() {
        if (currentReportCard != null) {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Save Report Card");
            fileChooser.setSelectedFile(new File("report_card.txt"));
            
            int userSelection = fileChooser.showSaveDialog(this);
            if (userSelection == JFileChooser.APPROVE_OPTION) {
                File fileToSave = fileChooser.getSelectedFile();
                FileManager.saveReportCard(currentReportCard, fileToSave.getAbsolutePath());
                FileManager.saveStudentData(currentReportCard.getStudent(), "students.dat");
                
                JOptionPane.showMessageDialog(this, 
                    "Report card saved successfully!\nFile: " + fileToSave.getName(), 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, 
                "No report card to save", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void setBackListener(ActionListener listener) {
        this.backListener = listener;
    }
    
    public void setNewStudentListener(ActionListener listener) {
        this.newStudentListener = listener;
    }
}