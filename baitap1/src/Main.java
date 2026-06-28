
import java.util.Scanner;
      void main() {
        StudentMananger mananger = new StudentMananger();
        Scanner scanner = new Scanner(System.in);
        String continueInput ;
        do{
            String name = Inputdata.getString(scanner , "Nhập tên sinh viên");
            int age  = Inputdata.getInt(scanner , "Nhập tuổi sinh viên ");
            double averageScore = Inputdata.getDouble(scanner , "Nhập điểm trung bình") ;
            Student student = new Student(name,age,averageScore);
            mananger.addStudents (student);

            continueInput = Inputdata.getString(scanner , "bạn có muốn thêm sinh viên hay không ? (y/n)");

        }while (continueInput.equalsIgnoreCase("y"));
        System.out.println("\nDanh sách sinh viên");
        mananger.displayStudents();
        scanner.close();
    }

