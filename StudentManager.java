import java.util.ArrayList;

public class StudentManager {

    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);

        System.out.println("Student added Successfully!");
    }

    public void viewStudents() {
        if (students.isEmpty()) {

            System.out.println("No Students Found!");
        } else {
            for (Student s : students) {
                s.displayStudent();
            }
        }
    }

    public void searchStudent(int searchId) {
        boolean found = false;

        for (Student s : students) {
            if (s.id == searchId) {
                s.displayStudent();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Student Not Found!");
        }
    }

    public void deleteStudent(int deleteId) {
        boolean deleted = false;

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).id == deleteId) {
                students.remove(i);
                System.out.println("Student Deleted Successfully!");
                deleted = true;
                break;
            }
        }
        if (!deleted) {
            System.out.println("Student Not Found!");
        }
    }

}
