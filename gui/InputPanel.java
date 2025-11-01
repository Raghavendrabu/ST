package gui;

import model.Student;
import model.Subject;
import model.ReportCard;
import service.GradeCalculator;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;

public class InputPanel extends JPanel {
    private JTextField nameField;
    private JTextField rollNoField;
    private JTextField classField;
    private JTable subjectsTable;
    private DefaultTableModel tableModel;
    private JButton generateButton;
    private JButton addSubjectButton;
    private ActionListener generateListener;
    
    public InputPanel() {
        initializeUI();
    }
    
    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title
        JLabel titleLabel = new JLabel("Student Report Card Generator", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(0, 100, 0));
        add(titleLabel, BorderLayout.NORTH);
        
        // Main content panel
        JPanel contentPanel = new JPanel(new BorderLayout(10, 10));
        
        // Student info panel
        JPanel infoPanel = createInfoPanel();
        contentPanel.add(infoPanel, BorderLayout.NORTH);
        
        // Subjects panel
        JPanel subjectsPanel = createSubjectsPanel();
        contentPanel.add(subjectsPanel, BorderLayout.CENTER);
        
        // Buttons panel
        JPanel buttonPanel = createButtonPanel();
        contentPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(contentPanel, BorderLayout.CENTER);
    }
    
    private JPanel createInfoPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Student Information"));
        
        panel.add(new JLabel("STUDENT NAME:"));
        nameField = new JTextField();
        panel.add(nameField);
        
        panel.add(new JLabel("USN:"));
        rollNoField = new JTextField();
        panel.add(rollNoField);
        
        panel.add(new JLabel("SEM:"));
        classField = new JTextField();
        panel.add(classField);
        
        return panel;
    }
    
    private JPanel createSubjectsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Subjects and Marks"));
        
        // Table setup
        String[] columns = {"Subject Name", "Marks Obtained", "Maximum Marks"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public Class<?> getColumnClass(int column) {
                return column == 0 ? String.class : Double.class;
            }
        };
        
        subjectsTable = new JTable(tableModel);
        subjectsTable.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(subjectsTable);
        
        // Add your custom subjects
        addDefaultSubjects();
        
        // Add subject button
        addSubjectButton = new JButton("Add Subject");
        addSubjectButton.addActionListener(e -> {
            // Reference 'e' to avoid unused parameter warning
            e.getSource();
            addEmptyRow();
        });
        
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(addSubjectButton, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private void addDefaultSubjects() {
        Object[][] defaultSubjects = {
            {"OS", 0, 100.0},
            {"ADA", 0, 100.0},
            {"IOT", 0, 100.0},
            {"COA", 0, 100.0},
            {"OOPS", 0, 100.0}
        };
        
        // Clear any existing rows first
        tableModel.setRowCount(0);
        
        // Add each subject to the table
        for (Object[] subject : defaultSubjects) {
            tableModel.addRow(subject);
        }
    }
    
    private void addEmptyRow() {
        tableModel.addRow(new Object[]{"", 0.0, 100.0});
    }
    
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout());
        
        generateButton = new JButton("Generate Report Card");
        generateButton.setBackground(new Color(0, 100, 0));
        generateButton.setForeground(Color.WHITE);
        generateButton.setFont(new Font("Arial", Font.BOLD, 16));
        generateButton.addActionListener(e -> {
            if (generateListener != null) {
                generateListener.actionPerformed(e);
            }
        });
        
        panel.add(generateButton);
        return panel;
    }
    
    public ReportCard generateReportCard() {
        try {
            // Validate inputs
            if (nameField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter student name", "Error", JOptionPane.ERROR_MESSAGE);
                return null;
            }
            
            if (rollNoField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter USN", "Error", JOptionPane.ERROR_MESSAGE);
                return null;
            }
            
            int rollNumber = Integer.parseInt(rollNoField.getText().trim());
            String name = nameField.getText().trim();
            String className = classField.getText().trim();
            
            // Create student
            Student student = new Student(name, rollNumber, className);
            
            // Add subjects
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                String subjectName = (String) tableModel.getValueAt(i, 0);
                if (subjectName == null || subjectName.trim().isEmpty()) {
                    continue; // Skip empty subject names
                }
                
                double marks = ((Number) tableModel.getValueAt(i, 1)).doubleValue();
                double maxMarks = ((Number) tableModel.getValueAt(i, 2)).doubleValue();
                
                student.addSubject(new Subject(subjectName.trim(), marks, maxMarks));
            }
            
            if (student.getSubjects().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please add at least one subject", "Error", JOptionPane.ERROR_MESSAGE);
                return null;
            }
            
            return GradeCalculator.generateReportCard(student);
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers for USN and marks", "Error", JOptionPane.ERROR_MESSAGE);
            return null;
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error generating report card: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
    
    public void clearForm() {
        nameField.setText("");
        rollNoField.setText("");
        classField.setText("");
        tableModel.setRowCount(0);
        addDefaultSubjects(); // Reset to default subjects when clearing
    }
    
    public void setGenerateListener(ActionListener listener) {
        this.generateListener = listener;
    }
}