package hungpt.bussiness;

import hungpt.model.Product;
import hungpt.presentation.ProductView;

import java.util.List;
import java.util.Scanner;

public interface IProductService {
    default List<Product> displayAll(){
        return List.of();
    }

    void addProduct(Scanner sc);
    void deleteProduct(Scanner sc);
    void updateProduct(Scanner sc);

    Product findById(String id);
    Product findByName(String keyword);
    void sortByPrice();
    void sortById();
}
