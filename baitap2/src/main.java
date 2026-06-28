import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        BookManager manager = new BookManager();
        Scanner scanner = new Scanner(System.in);
        int choice = -1 ;

        while (true){
            System.out.println("\n*************** MENU QUẢN LÝ SÁCH ***************");
            System.out.println("1. Thêm sách");
            System.out.println("2. Tìm kiếm sách");
            System.out.println("3. Hiển thị danh sách sách");
            System.out.println("4. Thoát");

            try {
                choice = InputData.getInt(scanner,"Lựa chọn của bạn: ");
                switch (choice){
                    case 1 :
                        String title = InputData.getString(scanner,"Nhap ten sach");
                        String author = InputData.getString(scanner,"Nhập tác giả: ");
                        int yearPublished = InputData.getInt(scanner,"Nhập năm xuất bản: ");
                        Book book = new Book (title,author,yearPublished);
                        manager.addBook(book);
                        System.out.println("Sach duoc them thanh cong");
                        break ;
                    case 2:
                        System.out.println("Nhap sach tim kiem");
                        String searchTitle = scanner.nextLine();
                        try {
                            Book foundBook = manager.findBook(searchTitle);
                            System.out.println("Thong tin sach da tim thay :" + foundBook);
                        } catch (Exception e){
                            System.out.println(e.getMessage());
                        }
                       break;
                    case 3 :
                        System.out.println("\nDanh sách sách:");
                        manager.displayBooks();
                        break;
                    case 4 :
                        System.out.println("Thoát chương trình.");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn lại.");

                }
            } catch (Exception e) {
                System.out.println("Lỗi nhập liệu! Vui lòng chọn một số hợp lệ.");
            }

        }
    }
}
