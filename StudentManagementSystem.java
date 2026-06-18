import java.util.Scanner;

public class StudentManagementSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1.Add Student");
            System.out.println("2.View Students");
            System.out.println("3.Search Student");
            System.out.println("4.Delete Student");
            System.out.println("5.Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter ID:");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Name:");
                    String name = sc.nextLine();

                    System.out.print("Enter Course:");
                    String course = sc.nextLine();

                    dao.addStudent(id, name, course);
                    break;
                case 2:
                    dao.viewStudents();
                    break;
                case 3:
                    System.out.print("Enter Student ID:");
                    int searchId = sc.nextInt();
                    dao.searchStudent(searchId);
                    break;
                case 4:
                    System.out.print("Enter Student ID to Delete:");
                    int deleteId = sc.nextInt();
                    dao.deleteStudent(deleteId);
                    break;
                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

}
