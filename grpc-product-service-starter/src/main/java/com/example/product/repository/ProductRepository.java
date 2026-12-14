
package com.example.product.repository;

import java.util.List;
import java.util.Optional;
import com.example.product.Product;
import java.util.ArrayList;

/**
 * TODO: Implement an in-memory repository containing at least seven products.
 * Include several categories and both available and unavailable products.
 *
 * After completing product.proto, import the generated Product message and
 * implement the methods below.
 */
public class ProductRepository {

    // TODO: Store products in an appropriate collection.
    private final List<Product> products = new ArrayList<>();

    public ProductRepository() {

        products.add(Product.newBuilder()
                .setProductId(1)
                .setName("Laptop")
                .setDescription("Gaming Laptop")
                .setPrice(45000)
                .setAvailable(true)
                .setCategory("Electronics")
                .setRating(4.5f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(2)
                .setName("Phone")
                .setDescription("Smartphone")
                .setPrice(25000)
                .setAvailable(true)
                .setCategory("Electronics")
                .setRating(4.5f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(3)
                .setName("Java Book")
                .setDescription("Programming Book")
                .setPrice(500)
                .setAvailable(true)
                .setCategory("Books")
                .setRating(4.5f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(4)
                .setName("Desk Lamp")
                .setDescription("LED Lamp")
                .setPrice(750)
                .setAvailable(false)
                .setCategory("Home")
                .setRating(4.5f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(5)
                .setName("Headphones")
                .setDescription("Wireless Headphones")
                .setPrice(3000)
                .setAvailable(true)
                .setCategory("Electronics")
                .setRating(4.5f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(6)
                .setName("Backpack")
                .setDescription("School Backpack")
                .setPrice(1200)
                .setAvailable(false)
                .setCategory("Accessories")
                .setRating(4.5f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(7)
                .setName("Coffee Machine")
                .setDescription("Automatic Coffee Machine")
                .setPrice(8000)
                .setAvailable(true)
                .setCategory("Home")
                .setRating(4.5f)
                .build());
    }

    public Optional<Product> findById(int productId) {
        // TODO: Find and return a product by its ID.
        return products.stream()
                .filter(product -> product.getProductId() == productId)
                .findFirst();
    }

    public List<Product> findAll() {
        // TODO: Return all products.
        return new ArrayList<>(products);
    }

    public List<Product> findAvailable() {
        // TODO: Return only products whose available field is true.
        return products.stream()
                .filter(Product::getAvailable)
                .toList();
    }
}
