package menu;

import model.Product;



import java.util.ArrayList;
import java.util.List;

public class ProductList {
    private List<Product> products = new ArrayList<>();

    public  void addProduct(Product product) {
        products.add(product);
    }
    public Product findById(int id) {
        for (Product product: products) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }

    public List<Product> getAllProducts() {
        return products;
    }
}



/*
public class ProductList {
    private Product[] products = new Product[100];
    private int size = 0;

    public void addProduct(Product product) {
        if (size < products.length) {
            products[size] = product;
            size++;
        }
    }

    public Product[] getAllProducts() {
        return products;
    }
    public int getSize() {
        return size;
    }
}

 */
