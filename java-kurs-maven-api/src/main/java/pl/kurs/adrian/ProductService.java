package pl.kurs.adrian;

import java.util.List;

public interface ProductService {

    void addProduct(Product product);

    List<Product> getAllProducts();
}