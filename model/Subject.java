package model;

public class Subject {
    private String name;
    private double marks;
    private double maxMarks;
    
    public Subject(String name, double marks, double maxMarks) {
        this.name = name;
        this.marks = marks;
        this.maxMarks = maxMarks;
    }
    
    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public double getMarks() { return marks; }
    public void setMarks(double marks) { this.marks = marks; }
    
    public double getMaxMarks() { return maxMarks; }
    public void setMaxMarks(double maxMarks) { this.maxMarks = maxMarks; }
    
    public double getPercentage() {
        return (marks / maxMarks) * 100;
    }
    
    @Override
    public String toString() {
        return String.format("Subject{name='%s', marks=%.2f/%.2f}", name, marks, maxMarks);
    }
}