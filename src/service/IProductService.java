package service;

import exception.InvalidProductException;
import model.Product;

public interface IProductService {
    void addProduct(Product product) throws InvalidProductException;
    void displayProduct(Product product);
    void updateQuantityById(int id) throws InvalidProductException;
    void deleteProductByQuantityZero(Product product);
}
