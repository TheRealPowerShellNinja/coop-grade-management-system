package model;


public class Grade {

    private Student student;
    private Course course;
    private Assignment assignment;
    private int correctAnswers;

    public Grade(Student student, Course course, Assignment assignment, int correctAnswers) {
        this.student = student;
        this.course = course;
        this.assignment = assignment;
        this.correctAnswers = correctAnswers;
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

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    @Override
    public String toString() {
        return "Student: " + student.getFirstName() + " " + student.getLastName() +
                ", Course: " + course.getCourseName() +
                ", Assignment: " + assignment.getTitle() +
                ", Correct Answers: " + correctAnswers;
    }
}