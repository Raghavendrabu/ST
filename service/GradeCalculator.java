package service;

import model.Student;
import model.ReportCard;

public class GradeCalculator {
    
    public static ReportCard generateReportCard(Student student) {
        return new ReportCard(student);
    }
    
    public static double calculateTotalMarks(Student student) {
        return student.getSubjects().stream()
                .mapToDouble(subject -> subject.getMarks())
                .sum();
    }
    
    public static double calculatePercentage(Student student) {
        double totalObtained = calculateTotalMarks(student);
        double totalMaxMarks = student.getSubjects().stream()
                .mapToDouble(subject -> subject.getMaxMarks())
                .sum();
        return (totalObtained / totalMaxMarks) * 100;
    }
}