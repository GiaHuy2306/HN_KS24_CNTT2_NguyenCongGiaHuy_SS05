package service;

import exception.InvalidProductException;
import model.Product;

public interface IProductService {
    void addProduct(Product product) throws InvalidProductException;
    void displayProduct();
    void updateQuantityById(int id, int quantity) throws InvalidProductException;
    void deleteProductByQuantityZero();
}
