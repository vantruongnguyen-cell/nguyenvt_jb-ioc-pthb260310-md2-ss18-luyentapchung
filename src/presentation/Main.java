package presentation;

import business.ProductManager;
import model.Product;

import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ProductManager manager = new ProductManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n********************PRODUCT MANAGEMENT****************");
            System.out.println("1. Danh sách sản phẩm\n2. Thêm mới sản phẩm\n3. Thống kê\n0. Thoát");
            System.out.print("Chọn: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: manager.listAll(); break;
                case 2:
                    try {
                        System.out.print("Tên sản phẩm: "); String name = sc.nextLine();
                        if (name.isEmpty()) throw new Exception("Tên không được để trống!");

                        System.out.print("Giá (>0): "); float price = Float.parseFloat(sc.nextLine());
                        if (price <= 0) throw new Exception("Giá phải lớn hơn 0!");

                        System.out.print("Tiêu đề: "); String title = sc.nextLine();
                        System.out.print("Danh mục: "); String catalog = sc.nextLine();

                        Product p = new Product();
                        p.setProductName(name);
                        p.setProductPrice(price);
                        p.setProductTitle(title);
                        p.setProductCatalog(catalog);
                        p.setProductCreated(new Date());
                        p.setProductStatus(true);

                        manager.addProduct(p);
                    } catch (Exception e) {
                        System.out.println("Dữ liệu không hợp lệ: " + e.getMessage());
                    }
                    break;
                case 3: manager.showStatistics(); break;
                case 0: System.exit(0);
            }
        }
    }
}
