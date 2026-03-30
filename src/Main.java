import service.GradeManagementService;

public class Main {
    public static void main(String[] args) {
        GradeManagementService service = new GradeManagementService();

        System.out.println("Co-Op Grade Management System Started");

        service.addStudent(1, "David", "Temple");
        System.out.println("Student added successfully");

        service.printAllStudents();

        service.addCourse(101, "Java Fundamentals");
        System.out.println("Course added successfully");

        service.addAssignmentToCourse(101, 1, "Quiz 1", 100);
        System.out.println("Assignment added to course");
        service.printAssignmentsForCourse(101);

        service.recordGrade(1, 101, 1, 95);
        System.out.println("Grade recorded successfully");
        service.printAllGrades();

        service.printStudentAverageForCourse(1, 101);

        service.printAllCourses();
    }
}