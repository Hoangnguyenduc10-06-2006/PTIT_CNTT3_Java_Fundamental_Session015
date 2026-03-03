package hungpt.presentation;

import hungpt.bussiness.IProductService;
import hungpt.bussiness.ProductServiceIplm;
import hungpt.model.Product;

import java.util.List;
import java.util.Scanner;

public class ProductView {
    private static final IProductService productService = new ProductServiceIplm();

    public static void showMenu(Scanner sc) {
        int choice = 0;
        do {
            System.out.println("""
                    +--------------------MENU-------------------+
                    |1. Hiển thị danh sách sản phẩm             |
                    |2. Thêm mới sản phẩm                       |
                    |3. Cập nhật thông tin sản phẩm             |
                    |4. Xóa sản phẩm                            |
                    |5. Sắp xếp sản phẩm                        |
                    |6. Lọc sản phẩm                            |
                    |7. Thoát                                   |
                    +-------------------------------------------+
                    """);
            System.out.println("Mời nhập lựa chọn : ");
            choice = Integer.parseInt(sc.nextLine());


            switch (choice) {
                case 1:
                    showListProduct();
                    break;
                case 2:
                    productService.addProduct(sc);
                    break;
                case 3:
                    productService.updateProduct(sc);
                    break;
                case 4:
                    productService.deleteProduct(sc);
                    break;
                case 5: {
                    int subChoice;
                    do {
                        System.out.println("1. Sắp xếp theo ID");
                        System.out.println("2. Sắp xếp theo Price");
                        System.out.println("3. Thoát");

                        System.out.print("Nhập lựa chọn: ");
                        subChoice = Integer.parseInt(sc.nextLine());

                        switch (subChoice) {
                            case 1:
                                productService.sortById();
                                break;
                            case 2:
                                productService.sortByPrice();
                                break;
                            case 3:
                                System.out.println("Thoát menu sắp xếp");
                                break;
                            default:
                                System.out.println("Lựa chọn sai!");
                        }
                    } while (subChoice != 3);
                }
                break;
                case 6: {
                    int subChoice;
                    do {
                        System.out.println("1. Tìm theo ID");
                        System.out.println("2. Tìm theo Name");
                        System.out.println("3. Thoát");

                        System.out.print("Nhập lựa chọn: ");
                        subChoice = Integer.parseInt(sc.nextLine());

                        switch (subChoice) {
                            case 1: {
                                System.out.print("Nhập ID: ");
                                String id = sc.nextLine();
                                Product p = productService.findById(id);
                                System.out.println(p != null ? p : "Không tìm thấy");
                                break;
                            }
                            case 2: {
                                System.out.print("Nhập Name: ");
                                String name = sc.nextLine();
                                Product p = productService.findByName(name);
                                System.out.println(p != null ? p : "Không tìm thấy");
                                break;
                            }
                            case 3:
                                System.out.println("Thoát menu tìm kiếm");
                                break;
                            default:
                                System.out.println("Lựa chọn sai!");
                        }
                    } while (subChoice != 3);
                }
                break;
                case 7:
                    System.out.println("Thoát thành công");
                    break;
            }
        } while (choice != 7);
    }

    private static void showListProduct() {
        List<Product> list = productService.displayAll();

        if (list.isEmpty()) {
            System.err.println("Khong có san pham nao !!!");
            return;
        }
        // in tiêu đề
        System.out.printf("+%s+%s+%s+%s+%s+%s+\n",
                "-".repeat(6),
                "-".repeat(27),
                "-".repeat(12),
                "-".repeat(7),
                "-".repeat(12),
                "-".repeat(22)
        );
        System.out.printf("| %-4s | %-25s | %-10s | %-5s | %-10s | %-20s |\n",
                "ID", "Name", "Price", "Stock", "Desc", "Created At"
        );
        System.out.printf("+%s+%s+%s+%s+%s+%s+\n",
                "-".repeat(6),
                "-".repeat(27),
                "-".repeat(12),
                "-".repeat(7),
                "-".repeat(12),
                "-".repeat(22)
        );


        for (Product p : list) {
            System.out.print(p);
        }

        System.out.printf("+%s+%s+%s+%s+%s+%s+\n",
                "-".repeat(6),
                "-".repeat(27),
                "-".repeat(12),
                "-".repeat(7),
                "-".repeat(12),
                "-".repeat(22)
        );
    }
}
