import java.util.Scanner;

public class baitap3 {
    public static void main(String[] args) {
        UserManager manager = new UserManager();
        Scanner scanner=new Scanner(System.in);
        int choice = -1 ;
        while (true){
            // Hiển thị menu
            System.out.println("\n*************** MENU QUẢN LÝ NGƯỜI DÙNG ***************");
            System.out.println("1. Thêm người dùng");
            System.out.println("2. Xóa người dùng");
            System.out.println("3. Hiển thị danh sách người dùng");
            System.out.println("4. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            try
                {
                choice=InputData2.getInt(scanner , "Lựa chọn của bạn ");
                switch (choice){
                    case 1:
                        String name = InputData2.getString(scanner ,"nhập tên người dùng ");
                        String email = InputData2.getString(scanner ,"Nhập email ");
                        String phoneNumber = InputData2.getString(scanner, "Nhập số điện thoại ") ;
                        User user = new User(name,email,phoneNumber);
                        manager.addUser(user);
                        System.out.println("Người dùng đã thêm thành công ");
                        break;
                        case 2:
                            String emailToRemove = InputData2.getString(scanner ,"Nhập email để xoá ");
                            if (manager.removeUser(emailToRemove)) {
                                System.out.println("Người dùng đã xoá thành công ");
                            } else {
                                System.out.println("Không tìm thấy email xoá");
                            }
                            break ;
                            case 3:
                                System.out.println("\nDanh sách người dùng:");
                                manager.displayUsers();
                                break;
                                case 4:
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
