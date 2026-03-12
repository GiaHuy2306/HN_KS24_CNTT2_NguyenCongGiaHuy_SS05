package repository;

import exception.InvalidProductException;
import model.Product;

import java.util.ArrayList;

public class ProductRepository {
    public static ArrayList<Product> products = new ArrayList<>();

    public static Product findById(int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }

    public ArrayList<Product> findAll() {
        return products;
    }

    public static Product updateQuantity(int id, int quantity){
        for (Product product : products) {
            if (product.getId() == id) {
                product.setQuantity(product.getQuantity() + quantity);
            }
        }
        return products.get(0);
    }
}
