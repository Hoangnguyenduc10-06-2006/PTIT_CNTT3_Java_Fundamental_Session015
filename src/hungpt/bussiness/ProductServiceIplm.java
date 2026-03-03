package hungpt.bussiness;

import hungpt.model.Product;

import java.util.*;

public class ProductServiceIplm implements IProductService {
    public static final List<Product> list = new ArrayList<>();

    static {
        list.add(new Product("P001", "Iphone 17 promax", 500, 2, "ngon thí", new Date()));
        list.add(new Product("P002", "IPhone 15 promax 512Gb", 600, 99, "Zin", new Date()));
        list.add(new Product("P003", "IPhone 16 promax 512Gb", 800, 99, "Zin", new Date()));
    }

    @Override
    public List<Product> displayAll() {
        return list;
    }

    @Override
    public void addProduct(Scanner sc) {
        System.out.printf("Mời nhập ID sản phẩm : ");
        String id = sc.nextLine();
        if (id.isEmpty()) {
            System.out.println("ID không được để trống");
            return;
        }

        boolean isExist = list.stream().anyMatch(p -> p.getId().equals(id));
        if (isExist) {
            System.out.println("ID đã tồn tại!");
            return;
        }
        System.out.printf("Mời nhập tên sản phẩm : ");
        String name = sc.nextLine();
        if (name.isEmpty()) {
            System.out.println("Tên không được để trống");
            return;
        }
        System.out.printf("Mời nhập giá sản phẩm : ");
        double price = Double.parseDouble(sc.nextLine());
        if (price < 0) {
            System.out.println("Giá không được âm");
            return;
        }
        System.out.printf("Mời nhập số lượng sản phẩm tồn : ");
        int stock = Integer.parseInt(sc.nextLine());
        if (stock < 0) {
            System.out.println("Số lượng không được để âm");
            return;
        }
        System.out.printf("Mời nhập mô tả sản phẩm : ");
        String decription = sc.nextLine();
        if (decription.isEmpty()) {
            System.out.println("Mô tả không được để trống");
            return;
        }


        list.add(new Product(id, name, price, stock, decription, new Date()));
        System.out.println("Thêm sản phẩm thành công");

    }

    @Override
    public void deleteProduct(Scanner sc) {
        System.out.printf("Mời nhập id cần xóa : ");
        String id = sc.nextLine();
        boolean found = false;

        Iterator<Product> iterator = list.iterator();
        while (iterator.hasNext()) {
            Product p = iterator.next();
            if (p.getId().equals(id)) {
                iterator.remove();
                found = true;
            }
        }

        if (found){
            System.out.println("Xóa phần tử thành công");
        }else {
            System.out.printf("Không tìm thấy phần tử có ID : %s",id);
        }

    }

    @Override
    public void updateProduct(Scanner sc) {
        System.out.printf("Mời nhập ID phần tử cần cập nhật : ");
        String id = sc.nextLine();
        boolean found = false;

        Iterator<Product> iterator = list.iterator();
        while (iterator.hasNext()) {
            Product p = iterator.next();
            if (p.getId().equals(id)) {
                System.out.printf("Mời nhập tên sản phẩm : ");
                String name = sc.nextLine();
                if (name.isEmpty()) {
                    System.out.println("Tên không được để trống");
                    return;
                }
                System.out.printf("Mời nhập giá sản phẩm : ");
                double price = Double.parseDouble(sc.nextLine());
                if (price < 0) {
                    System.out.println("Giá không được âm");
                    return;
                }
                System.out.printf("Mời nhập số lượng sản phẩm tồn : ");
                int stock = Integer.parseInt(sc.nextLine());
                if (stock < 0) {
                    System.out.println("Số lượng không được để âm");
                    return;
                }
                System.out.printf("Mời nhập mô tả sản phẩm : ");
                String decription = sc.nextLine();
                if (decription.isEmpty()) {
                    System.out.println("Mô tả không được để trống");
                    return;
                }
                p.setName(name);
                p.setPrice(price);
                p.setStock(stock);
                p.setDecription(decription);
                found = true;
            }
        }

        if (found){
            System.out.println("Cập nhật phần tử thành công");
        }else {
            System.out.printf("Không tìm thấy phần tử có ID : %s",id);
        }
    }


    public Product findById(String id){
        for (Product p : list) {
            if (p.getId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    public Product findByName(String keyword) {
        for (Product p : list) {
            if (p.getName().toLowerCase().contains(keyword.toLowerCase())) {
                return p;
            }
        }
        return null;
    }

    public void sortByPrice() {
        list.sort(Comparator.comparing(Product::getPrice));

        for (Product p : list) {
            System.out.println(p.toString());
        }
    }

    public void sortById() {
        list.sort(Comparator.comparing(Product::getId));

        for (Product p : list) {
            System.out.println(p.toString());;
        }
    }
}
