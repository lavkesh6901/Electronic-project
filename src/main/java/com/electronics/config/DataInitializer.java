package com.electronics.config;

import com.electronics.entity.Product;
import com.electronics.entity.User;
import com.electronics.repository.ProductRepository;
import com.electronics.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public DataInitializer(UserRepository userRepository,
                           ProductRepository productRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // Add a small delay to ensure everything is initialized
        Thread.sleep(1000);

        initializeAdminUser();
        initializeProducts();
    }

    private void initializeAdminUser() {
        if (userRepository.findByEmail("admin@electrorepair.com").isEmpty()) {
            User admin = new User();
            admin.setEmail("admin@electrorepair.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setFirstName("Admin");
            admin.setLastName("User");
            admin.setPhone("+1 (555) 123-4567");
            admin.setRole("ADMIN");

            userRepository.save(admin);
            System.out.println("=== ADMIN USER CREATED ===");
            System.out.println("Email: admin@electrorepair.com");
            System.out.println("Password: admin123");
            System.out.println("==========================");
        }
    }

    private void initializeProducts() {
        if (productRepository.count() == 0) {
            // Sample products
            Product iPhone = new Product();
            iPhone.setName("iPhone 14 Pro");
            iPhone.setDescription("Latest Apple smartphone with advanced camera system");
            iPhone.setPrice(new BigDecimal("999.99"));
            iPhone.setCategory("Smartphones");
            iPhone.setBrand("Apple");
            iPhone.setStockQuantity(50);

            Product samsung = new Product();
            samsung.setName("Samsung Galaxy S23");
            samsung.setDescription("Powerful Android smartphone");
            samsung.setPrice(new BigDecimal("899.99"));
            samsung.setCategory("Smartphones");
            samsung.setBrand("Samsung");
            samsung.setStockQuantity(75);

            Product macbook = new Product();
            macbook.setName("MacBook Pro 16\"");
            macbook.setDescription("Professional laptop for creative work");
            macbook.setPrice(new BigDecimal("2399.99"));
            macbook.setCategory("Laptops");
            macbook.setBrand("Apple");
            macbook.setStockQuantity(25);

            Product dell = new Product();
            dell.setName("Dell XPS 15");
            dell.setDescription("High-performance Windows laptop");
            dell.setPrice(new BigDecimal("1799.99"));
            dell.setCategory("Laptops");
            dell.setBrand("Dell");
            dell.setStockQuantity(40);

            Product headphones = new Product();
            headphones.setName("Sony WH-1000XM4");
            headphones.setDescription("Noise-canceling wireless headphones");
            headphones.setPrice(new BigDecimal("349.99"));
            headphones.setCategory("Audio");
            headphones.setBrand("Sony");
            headphones.setStockQuantity(100);

            productRepository.save(iPhone);
            productRepository.save(samsung);
            productRepository.save(macbook);
            productRepository.save(dell);
            productRepository.save(headphones);

            System.out.println("=== SAMPLE PRODUCTS CREATED ===");
        }
    }
}