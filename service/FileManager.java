package service;

import model.Student;
import model.Subject;
import model.ReportCard;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    
    public static void saveStudentData(Student student, String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename, true))) {
            writer.println("STUDENT_DATA");
            writer.println(student.getName());
            writer.println(student.getRollNumber());
            writer.println(student.getClassName());
            writer.println("SUBJECTS_START");
            for (Subject subject : student.getSubjects()) {
                writer.println(subject.getName() + "," + subject.getMarks() + "," + subject.getMaxMarks());
            }
            writer.println("SUBJECTS_END");
            writer.println("STUDENT_END");
        } catch (IOException e) {
            System.err.println("Error saving student data: " + e.getMessage());
        }
    }
    
    public static void saveReportCard(ReportCard reportCard, String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.print(reportCard.generateReport());
        } catch (IOException e) {
            System.err.println("Error saving report card: " + e.getMessage());
        }
    }
    
    public static List<Student> loadStudents(String filename) {
        List<Student> students = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            Student currentStudent = null;
            List<Subject> currentSubjects = null;
            
            while ((line = reader.readLine()) != null) {
                if (line.equals("STUDENT_DATA")) {
                    String name = reader.readLine();
                    int rollNumber = Integer.parseInt(reader.readLine());
                    String className = reader.readLine();
                    currentStudent = new Student(name, rollNumber, className);
                    currentSubjects = new ArrayList<>();
                    
                    reader.readLine(); // Read "SUBJECTS_START"
                    String subjectLine;
                    while (!(subjectLine = reader.readLine()).equals("SUBJECTS_END")) {
                        String[] parts = subjectLine.split(",");
                        String subjectName = parts[0];
                        double marks = Double.parseDouble(parts[1]);
                        double maxMarks = Double.parseDouble(parts[2]);
                        currentSubjects.add(new Subject(subjectName, marks, maxMarks));
                    }
                    currentStudent.setSubjects(currentSubjects);
                    students.add(currentStudent);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading students: " + e.getMessage());
        }
        return students;
    }
}