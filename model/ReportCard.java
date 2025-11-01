package model;

import java.util.List;

public class ReportCard {
    private Student student;
    private double totalMarks;
    private double percentage;
    private String grade;
    private String result;
    
    public ReportCard(Student student) {
        this.student = student;
        calculateResults();
    }
    
    private void calculateResults() {
        List<Subject> subjects = student.getSubjects();
        double totalObtained = 0;
        double totalMaxMarks = 0;
        
        for (Subject subject : subjects) {
            totalObtained += subject.getMarks();
            totalMaxMarks += subject.getMaxMarks();
        }
        
        this.totalMarks = totalObtained;
        this.percentage = (totalObtained / totalMaxMarks) * 100;
        this.grade = calculateGrade(percentage);
        this.result = percentage >= 40 ? "PASS" : "FAIL";
    }
    
    private String calculateGrade(double percentage) {
        if (percentage >= 90) return "A+";
        else if (percentage >= 80) return "A";
        else if (percentage >= 70) return "B";
        else if (percentage >= 60) return "C";
        else if (percentage >= 50) return "D";
        else if (percentage >= 40) return "E";
        else return "F";
    }
    
    // Getters
    public Student getStudent() { return student; }
    public double getTotalMarks() { return totalMarks; }
    public double getPercentage() { return percentage; }
    public String getGrade() { return grade; }
    public String getResult() { return result; }
    
    public String generateReport() {
        StringBuilder report = new StringBuilder();
        int width = 45;
        
        // Center alignment function
        java.util.function.Function<String, String> center = (text) -> {
            if (text.length() >= width) return text;
            int spaces = (width - text.length()) / 2;
            return " ".repeat(spaces) + text;
        };
        
        report.append("═".repeat(width)).append("\n");
        report.append(center.apply("STUDENT REPORT CARD")).append("\n");
        report.append("═".repeat(width)).append("\n");
        report.append(center.apply("Name: " + student.getName())).append("\n");
        report.append(center.apply("Roll No: " + student.getRollNumber())).append("\n");
        report.append(center.apply("Class: " + student.getClassName())).append("\n");
        report.append("─".repeat(width)).append("\n");
        report.append(center.apply("MARKS SUMMARY")).append("\n");
        report.append("─".repeat(width)).append("\n");
        
        // Subjects in a centered list
        for (Subject subject : student.getSubjects()) {
            String subjectInfo = String.format("%s: %.2f/%.0f (%.2f%%)", 
                subject.getName(), subject.getMarks(), subject.getMaxMarks(), subject.getPercentage());
            report.append(center.apply(subjectInfo)).append("\n");
        }
        
        report.append("─".repeat(width)).append("\n");
        report.append(center.apply(String.format("Total Marks: %.2f", totalMarks))).append("\n");
        report.append(center.apply(String.format("Percentage: %.2f%%", percentage))).append("\n");
        report.append(center.apply("Grade: " + grade)).append("\n");
        report.append(center.apply("Result: " + result)).append("\n");
        report.append("═".repeat(width)).append("\n");
        
        return report.toString();
    }
}