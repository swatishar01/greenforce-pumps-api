package com.example.greenforce_pumps_api.Database;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.greenforce_pumps_api.model.Product;
// This interface extends JpaRepository to provide CRUD operations for Product entities
// It allows us to perform operations like saving, deleting, and finding products in the database
import org.springframework.stereotype.Repository;


@Repository

public interface    ProductDatabase extends  JpaRepository<Product, Long> {
    // No additional methods are needed here as JpaRepository provides all necessary CRUD operations
    // You can define custom query methods if needed, e.g., findByName, findByModelNumber, etc.
}
