import java.util.Scanner;
import service.GradeManagementService;


public class Main {
    public static void main(String[] args) {
        GradeManagementService service = new GradeManagementService();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Co-Op Grade Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Add Course");
            System.out.println("4. View Courses");
            System.out.println("5. Add Assignment to Course");
            System.out.println("6. View Assignments for Course");
            System.out.println("7. Record Grade");
            System.out.println("8. View All Grades");
            System.out.println("9. View Student Average for Course");
            System.out.println("10. Exit");
            System.out.print("Select an option: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter student ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter first name: ");
                    String firstName = scanner.nextLine();

                    System.out.print("Enter last name: ");
                    String lastName = scanner.nextLine();

                    service.addStudent(id, firstName, lastName);
                    System.out.println("Student added successfully");
                    break;

                case 2:
                    service.printAllStudents();
                    break;

                case 3:
                    System.out.print("Enter course ID: ");
                    int courseId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter course name: ");
                    String courseName = scanner.nextLine();

                    service.addCourse(courseId, courseName);
                    System.out.println("Course added successfully");
                    break;

                case 4:
                    service.printAllCourses();
                    break;

                case 5:
                    System.out.print("Enter course ID: ");
                    int courseIdForAssignment = scanner.nextInt();

                    System.out.print("Enter assignment ID: ");
                    int assignmentId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter assignment title: ");
                    String title = scanner.nextLine();

                    System.out.print("Enter total questions: ");
                    int totalQuestions = scanner.nextInt();

                    service.addAssignmentToCourse(courseIdForAssignment, assignmentId, title, totalQuestions);
                    System.out.println("Assignment added successfully");
                    break;

                case 6:
                    System.out.print("Enter course ID: ");
                    int courseIdToView = scanner.nextInt();

                    service.printAssignmentsForCourse(courseIdToView);
                    break;

                case 7:
                    System.out.print("Enter student ID: ");
                    int studentId = scanner.nextInt();

                    System.out.print("Enter course ID: ");
                    int courseIdForGrade = scanner.nextInt();

                    System.out.print("Enter assignment ID: ");
                    int assignmentIdForGrade = scanner.nextInt();

                    System.out.println("Enter number of correct answers:");
                    int correctAnswers = scanner.nextInt();

                    service.recordGrade(studentId, courseIdForGrade, assignmentIdForGrade, correctAnswers);
                    System.out.println("Grade recorded successfully");
                    break;

                case 8:
                    service.printAllGrades();
                    break;

                case 9:
                    System.out.print("Enter student ID: ");
                    int studentIdForAverage = scanner.nextInt();

                    System.out.print("Enter course ID: ");
                    int courseIdForAverage = scanner.nextInt();

                    service.printStudentAverageForCourse(studentIdForAverage, courseIdForAverage);
                    break;

                case 10:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option");
            }
        }
    }
}