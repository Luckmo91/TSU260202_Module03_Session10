
import java.util.ArrayList;

public class StudentMananger {
    private ArrayList<Student> students;
    public StudentMananger() {
        students = new ArrayList<>();
    }

    public void addStudents(Student student) {
        this.students.add(student);
    }
    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("Chưa có trong danh sách ");
        } else  {
            for (Student student : students) {
                System.out.println(student);
            }
        }
    }
}
