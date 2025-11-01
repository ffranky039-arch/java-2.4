package view;

import controller.StudentController;
import model.Student;
import java.util.*;

public class StudentView {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        StudentController controller = new StudentController();

        while (true) {
            System.out.println("\n1. Add Student\n2. View Students\n3. Update Marks\n4. Delete Student\n5. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter Name: ");
                    String name = sc.next();
                    System.out.print("Enter Department: ");
                    String dept = sc.next();
                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();
                    controller.addStudent(new Student(id, name, dept, marks));
                    System.out.println("Student added successfully!");
                }
                case 2 -> {
                    List<Student> list = controller.getAllStudents();
                    list.forEach(s -> System.out.println(s.getStudentID() + " " + s.getName() + " " + s.getDepartment() + " " + s.getMarks()));
                }
                case 3 -> {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter new Marks: ");
                    double marks = sc.nextDouble();
                    controller.updateMarks(id, marks);
                    System.out.println("Marks updated successfully!");
                }
                case 4 -> {
                    System.out.print("Enter ID to delete: ");
                    int id = sc.nextInt();
                    controller.deleteStudent(id);
                    System.out.println("Student deleted successfully!");
                }
                case 5 -> System.exit(0);
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}