import model.Product;
import service.ProductService;

import java.util.Scanner;

import static repository.ProductRepository.products;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static ProductService productService = new ProductService();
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
                    System.out.print("Nhập ID: ");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.print("Nhập tên sản phẩm: ");
                    String name = sc.nextLine();
                    System.out.print("Nhập giá: ");
                    double price = Double.parseDouble(sc.nextLine());
                    System.out.print("Nhập số lượng: ");
                    int quantity = Integer.parseInt(sc.nextLine());
                    System.out.print("Category: ");
                    String category = sc.nextLine();
                    Product product = new Product(id, name, price, quantity, category);
                    products.add(product);
                    break;
                case 2:
                    productService.displayProduct();
                    break;
                case 3:
                    System.out.print("Nhập id muốn cập nhật: ");
                    int findId = Integer.parseInt(sc.nextLine());
                    System.out.print("Nhập số lượng muốn thêm: ");
                    int quantityBonus = Integer.parseInt(sc.nextLine());
                    productService.updateQuantityById(findId, quantityBonus);
                    break;
                case 4:
                    productService.deleteProductByQuantityZero();
                    break;
                case 5:
                    System.out.println("Đã thoát chương trình");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ");
                    break;
            }
        }
    }
}
