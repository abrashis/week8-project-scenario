public class GradeCalculator {
    private double marks;
    
    public GradeCalculator(double marks) {
        this.marks = marks;
    }
    
    public char calculateGrade() {
        if (marks >= 90) return 'A';
        else if (marks >= 80) return 'B';
        else if (marks >= 70) return 'C';
        else if (marks >= 60) return 'D';
        else return 'F';
    }
}
