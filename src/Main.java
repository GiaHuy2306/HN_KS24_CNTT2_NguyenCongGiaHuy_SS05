import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("=========PRODUCT MANAGEMENT SYSTEM=========\n" +
                    "1. Thêm sản phẩm mới\n" +
                    "2. Hiển thị danh sách sản phẩm \n" +
                    "3. Cập nhật số lượng theo ID\n" +
                    "4. Xóa sản phẩm đã hết hàng \n" +
                    "5. Thoát chương trình\n" +
                    "=============================================\n" +
                    "Lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:

                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                default:
                    break;
            }
        }
    }
}
