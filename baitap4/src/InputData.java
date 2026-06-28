import java.nio.channels.ScatteringByteChannel;
import java.util.Scanner;

public class InputData {
    public static String getString(Scanner scanner , String suggest){
        String input = "";
        do {
            System.out.println(suggest);
            input = scanner.nextLine();
            if (input.isEmpty()){
                System.out.println("Vui long nhap du lieu");
            }
        } while (input.isEmpty());
        return input ;
    }
    public static int getInt (Scanner scanner , String suggest){
        String rs = "";
        do {
            System.out.println(suggest);
            rs = scanner.nextLine();
            try{
                if (rs.isEmpty()){
                    System.out.println("Vui long khong de trong");
                } else if (Integer.parseInt(rs) < 0) {
                    System.out.println("Hay nhap so nguyen = 0");
                } else {
                    break;
                }

            }catch (Exception e){
                System.out.println("Vui long nhap so nguyen >= 0");
            }

        } while (true);
        return Integer.parseInt(rs) ;
    }
    public static double getDouble (Scanner scanner , String suggest){
        String rs = "";
        do {
            System.out.println(suggest);
            rs = scanner.nextLine();
            try {
                if (rs.isEmpty()){
                    System.out.println("Vui long khong bo trong");
                } else if (Double.parseDouble(rs)<0){
                    System.out.println("Hay nhap so nguyen >= 0");
                } else {
                    break;
                }
            } catch (Exception e) {
                System.out.println("Vui long nhap so nguyen >= 0");
            }
        } while (true);
        return Double.parseDouble(rs);
    }
}
