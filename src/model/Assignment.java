package model;


public class Assignment {

    private int assignmentId;
    private String title;
    private double maxPoints;

    public Assignment(int assignmentId, String title, double maxPoints) {
        this.assignmentId = assignmentId;
        this.title = title;
        this.maxPoints = maxPoints;
    }

    public int getAssignmentId() {
        return assignmentId;
    }

    public String getTitle() {
        return title;
    }

    public double getMaxPoints() {
        return maxPoints;
    }

    @Override
    public String toString() {
        return "Assignment ID: " + assignmentId +
                ", Title: " + title +
                ", Max Points: " + maxPoints;
    }
}