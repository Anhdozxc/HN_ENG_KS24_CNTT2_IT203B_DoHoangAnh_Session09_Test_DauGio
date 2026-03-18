import java.util.Scanner;
import java.util.List;
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ProductDatabase db = ProductDatabase.getInstance();
        while (true) {
            System.out.println("------Quan Ly San Pham--------");
            System.out.println("1. Them san pham");
            System.out.println("2. Xem danh sach");
            System.out.println("3. Cap nhat san pham");
            System.out.println("4. Xoa san pham");
            System.out.println("5. Thoat");
            System.out.println("Lua chon: ");

            int choice = sc.nextInt();
            sc.nextLine();
            if(choice == 1) {
                System.out.println("Loai (1-Physical, 2 -Digital): ");
                int type = sc.nextInt();
                sc.nextLine();
                System.out.println("ID: ");
                String id = sc.nextLine();
                System.out.println("Name: ");
                String name = sc.nextLine();
                System.out.println("Price: ");
                double
            }
        }
    }
}

