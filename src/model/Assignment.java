package model;


public class Assignment {

    private int assignmentId;
    private String title;
    private int totalQuestions;

    public Assignment(int assignmentId, String title, int totalQuestions) {
        this.assignmentId = assignmentId;
        this.title = title;
        this.totalQuestions = totalQuestions;
    }

    public int getAssignmentId() {
        return assignmentId;
    }

    public String getTitle() {
        return title;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    @Override
    public String toString() {
        return "Assignment ID: " + assignmentId +
                ", Title: " + title +
                ", Total Questions: " + totalQuestions;
    }
}