package service;

import exception.InvalidProductException;
import model.Product;
import repository.ProductRepository;

import java.security.Provider;

public class ProductService implements IProductService {

    private ProductRepository productRepository = new ProductRepository();
    @Override
    public void addProduct(Product product) throws InvalidProductException {

        if (ProductRepository.findById(product.getId()).equals(product.getId())) {
            throw new InvalidProductException("ID sản phẩm đã tồn tại");
        }

        if (product == null) {
            throw new IllegalArgumentException("Sản phẩm không hợp lệ");
        }
        if(ProductRepository.findById(product.getId()) != null) {
            System.out.println("Sản phẩm đã tồn tại");
        }
        ProductRepository.products.add(product);
        System.out.println("Thêm sản phẩm thành công");
    }

    @Override
    public void displayProduct(Product product) {
        productRepository.findAll().forEach(System.out::println);
    }

    @Override
    public void updateQuantityById(int id) throws InvalidProductException {
        if (!ProductRepository.findById(id).equals(id)) {
            throw new InvalidProductException("Không tìm thấy ID sản phẩm");
        }
    }

    @Override
    public void deleteProductByQuantityZero(Product product) {
        for ()
    }
}
