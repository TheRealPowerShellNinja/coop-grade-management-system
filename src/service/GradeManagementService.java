package service;

import model.Student;
import model.Course;
import model.Assignment;
import model.Grade;

import java.util.ArrayList;
import java.util.List;

public class GradeManagementService {

    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private List<Grade> grades = new ArrayList<>();

    // Student
    public void addStudent(Student student) {
        students.add(student);
    }

    public void addStudent(int id, String firstName, String lastName) {
        Student student = new Student(id, firstName, lastName);
        students.add(student);
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public void printAllStudents() {
        for (Student student : students) {
            System.out.println(student);
        }
    }

    // Courses
    public void addCourse(Course course) {
        courses.add(course);
    }

    public void addCourse(int id, String name) {
        Course course = new Course(id, name);
        courses.add(course);
    }

    public List<Course> getAllCourses() {
        return courses;
    }

    public void printAllCourses() {
        for (Course course : courses) {
            System.out.println(course);
        }
    }

    public void addAssignmentToCourse(int courseId, int assignmentId, String title, int totalQuestions) {
        for (Course course : courses) {
            if (course.getCourseId() == courseId) {
                Assignment assignment = new Assignment(assignmentId, title, totalQuestions);
                course.addAssignment(assignment);
                return;
            }
        }
        System.out.println("Course not found");
    }

    public void printAssignmentsForCourse(int courseId) {
        for (Course course : courses) {
            if (course.getCourseId() == courseId) {
                for (Assignment assignment : course.getAssignments()) {
                    System.out.println(assignment);
                }
                return;
            }
        }
        System.out.println("Course not found");
    }

    // Grades
    public void recordGrade(int studentId, int courseId, int assignmentId, int correctAnswers) {
        Student foundStudent = null;
        Course foundCourse = null;
        Assignment foundAssignment = null;

        for (Student student : students) {
            if (student.getStudentId() == studentId) {
                foundStudent = student;
                break;
            }
        }

        for (Course course : courses) {
            if (course.getCourseId() == courseId) {
                foundCourse = course;

                for (Assignment assignment : course.getAssignments()) {
                    if (assignment.getAssignmentId() == assignmentId) {
                        foundAssignment = assignment;
                        break;
                    }
                }

                break;
            }
        }

        if (foundStudent != null && foundCourse != null && foundAssignment != null) {
            Grade grade = new Grade(foundStudent, foundCourse, foundAssignment, correctAnswers);
            grades.add(grade);
        } else {
            System.out.println("Unable to record grade. Student, course, or assignment not found.");
        }
    }

    public void printAllGrades() {
        for (Grade grade : grades) {
            double percentage = ((double) grade.getCorrectAnswers() / grade.getAssignment().getTotalQuestions()) * 100;
            String formattedPercentage = String.format("%.1f", percentage);

            System.out.println(
                    "Student: " + grade.getStudent().getFirstName() + " " + grade.getStudent().getLastName() +
                            ", Course: " + grade.getCourse().getCourseName() +
                            ", Assignment: " + grade.getAssignment().getTitle() +
                            ", Correct Answers: " + grade.getCorrectAnswers() +
                            "/" + grade.getAssignment().getTotalQuestions() +
                            ", Percentage: " + formattedPercentage + "%"
            );
        }
    }

    public void printStudentAverageForCourse(int studentId, int courseId) {
        double totalPercentage = 0;
        int count = 0;

        for (Grade grade : grades) {
            if (grade.getStudent().getStudentId() == studentId &&
                    grade.getCourse().getCourseId() == courseId) {

                double percentage = ((double) grade.getCorrectAnswers() / grade.getAssignment().getTotalQuestions()) * 100;
                totalPercentage += percentage;
                count++;
            }
        }

        if (count > 0) {
            double average = totalPercentage / count;
            String formattedAverage = String.format("%.1f", average);
            System.out.println("Average: " + formattedAverage + "%");
        } else {
            System.out.println("No grades found for that student in that course.");
        }
    }
}