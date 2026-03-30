package model;


public class Grade {

    private Student student;
    private Course course;
    private Assignment assignment;
    private double score;

    public Grade(Student student, Course course, Assignment assignment, double score) {
        this.student = student;
        this.course = course;
        this.assignment = assignment;
        this.score = score;
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public Assignment getAssignment() {
        return assignment;
    }

    public double getScore() {
        return score;
    }

    @Override
    public String toString() {
        return "Student: " + student.getFirstName() + " " + student.getLastName() +
                ", Course: " + course.getCourseName() +
                ", Assignment: " + assignment.getTitle() +
                ", Score: " + score;
    }
}