package com.example.greenforce_pumps_api.service;
import org.springframework.stereotype.Service;
import com.example.greenforce_pumps_api.Database.ProductDatabase;
import com.example.greenforce_pumps_api.model.Product;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;

@Service


public class ProductService {
    private final ProductDatabase productDatabase;

    @Autowired
    // This annotation is used to inject the ProductDatabase dependency into the ProductService
    public ProductService(ProductDatabase productDatabase)
    {

        this.productDatabase = productDatabase;
    }

    // This method retrieves all products from the database

     //Retrieves all products.
     // @return A list of all products.

    public List<Product> getAllProducts() {

        return productDatabase.findAll();
    }

    public Optional<Product> getProductById(Long id) {

        return productDatabase.findById(id);
    }

    public Product createProduct(Product product) {

        return productDatabase.save(product);
    }

    public Product updateProduct(Long id, Product productDetails) {
        if (!productDatabase.existsById(id)) {
            throw new RuntimeException("Product not found with id: " + id);
        }
        productDetails.setId(id);
        return productDatabase.save(productDetails);
    }

    public void deleteProduct(Long id) {
        if (!productDatabase.existsById(id)) {
            throw new RuntimeException("Product not found with id: " + id);
        }
        productDatabase.deleteById(id);
    }

}
