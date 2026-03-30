package model;


import java.util.ArrayList;
import java.util.List;

public class Course {

    private int courseId;
    private String courseName;
    private List<Assignment> assignments;

    public Course(int courseId, String courseName) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.assignments = new ArrayList<>();
    }

    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public List<Assignment> getAssignments() {
        return assignments;
    }

    public void addAssignment(Assignment assignment) {
        assignments.add(assignment);
    }

    @Override
    public String toString() {
        return "Course ID: " + courseId +
                ", Name: " + courseName;
    }
}