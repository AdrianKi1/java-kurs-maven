package pl.kurs.adrian;

import java.util.ArrayList;
import java.util.List;

public class ProductServiceImpl implements ProductService {

    private final List<Product> products = new ArrayList<>();

    @Override
    public void addProduct(Product product) {
        products.add(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return List.copyOf(products);
    }
}