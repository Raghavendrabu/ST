package model;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private String name;
    private int rollNumber;
    private String className;
    private List<Subject> subjects;
    
    public Student(String name, int rollNumber, String className) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.className = className;
        this.subjects = new ArrayList<>();
    }
    
    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public int getRollNumber() { return rollNumber; }
    public void setRollNumber(int rollNumber) { this.rollNumber = rollNumber; }
    
    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }
    
    public List<Subject> getSubjects() { return subjects; }
    public void setSubjects(List<Subject> subjects) { this.subjects = subjects; }
    
    public void addSubject(Subject subject) {
        this.subjects.add(subject);
    }
    
    @Override
    public String toString() {
        return "Student{name='" + name + "', rollNumber=" + rollNumber + ", class='" + className + "'}";
    }
}