package com.lippanart.ecommerce.config;

import com.lippanart.ecommerce.model.Category;
import com.lippanart.ecommerce.model.Product;
import com.lippanart.ecommerce.model.User;
import com.lippanart.ecommerce.service.CategoryService;
import com.lippanart.ecommerce.service.ProductService;
import com.lippanart.ecommerce.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    
    private final UserService userService;
    private final CategoryService categoryService;
    private final ProductService productService;
    
    @Override
    public void run(String... args) throws Exception {
        
        User admin = new User();
        admin.setUsername("admin");
        admin.setEmail("admin@lippanart.com");
        admin.setPassword("admin123");
        admin.setFullName("Admin User");
        admin.setRole(User.Role.ADMIN);
        admin.setActive(true);
        userService.registerUser(admin);
        
        User seller1 = new User();
        seller1.setUsername("seller1");
        seller1.setEmail("seller1@lippanart.com");
        seller1.setPassword("seller123");
        seller1.setFullName("Rajesh Kumar");
        seller1.setPhone("9876543210");
        seller1.setAddress("123 Art Street, Kutch, Gujarat");
        seller1.setRole(User.Role.SELLER);
        seller1.setActive(true);
        seller1 = userService.registerUser(seller1);
        
        User seller2 = new User();
        seller2.setUsername("seller2");
        seller2.setEmail("seller2@lippanart.com");
        seller2.setPassword("seller123");
        seller2.setFullName("Priya Sharma");
        seller2.setPhone("9876543211");
        seller2.setAddress("456 Craft Lane, Ahmedabad, Gujarat");
        seller2.setRole(User.Role.SELLER);
        seller2.setActive(true);
        seller2 = userService.registerUser(seller2);
        
        User customer = new User();
        customer.setUsername("customer");
        customer.setEmail("customer@example.com");
        customer.setPassword("customer123");
        customer.setFullName("John Doe");
        customer.setPhone("9876543212");
        customer.setAddress("789 Buyer Road, Mumbai, Maharashtra");
        customer.setRole(User.Role.CUSTOMER);
        customer.setActive(true);
        userService.registerUser(customer);
        
        Category traditional = new Category();
        traditional.setName("Traditional Lippan");
        traditional.setDescription("Traditional Lippan art with mirror work");
        traditional.setImageUrl("https://via.placeholder.com/300x200?text=Traditional+Lippan");
        traditional = categoryService.createCategory(traditional);
        
        Category modern = new Category();
        modern.setName("Modern Lippan");
        modern.setDescription("Contemporary Lippan art designs");
        modern.setImageUrl("https://via.placeholder.com/300x200?text=Modern+Lippan");
        modern = categoryService.createCategory(modern);
        
        Category mandala = new Category();
        mandala.setName("Mandala Lippan");
        mandala.setDescription("Mandala patterns in Lippan art");
        mandala.setImageUrl("https://via.placeholder.com/300x200?text=Mandala+Lippan");
        mandala = categoryService.createCategory(mandala);
        
        Product product1 = new Product();
        product1.setName("Traditional Peacock Lippan Art");
        product1.setDescription("Beautiful handcrafted peacock design with intricate mirror work. Perfect for home decoration.");
        product1.setPrice(new BigDecimal("1500.00"));
        product1.setStock(10);
        product1.setImageUrl("https://via.placeholder.com/400x400?text=Peacock+Lippan+Art");
        product1.setDimensions("12x12 inches");
        product1.setMaterial("Clay, Mirror, Wood Base");
        product1.setCategory(traditional);
        product1.setSeller(seller1);
        product1.setActive(true);
        product1.setFeatured(true);
        productService.createProduct(product1);
        
        Product product2 = new Product();
        product2.setName("Elephant Lippan Wall Hanging");
        product2.setDescription("Elegant elephant design with traditional mirror work. Brings positive energy to your space.");
        product2.setPrice(new BigDecimal("1800.00"));
        product2.setStock(8);
        product2.setImageUrl("https://via.placeholder.com/400x400?text=Elephant+Lippan");
        product2.setDimensions("14x14 inches");
        product2.setMaterial("Clay, Mirror, Wood Base");
        product2.setCategory(traditional);
        product2.setSeller(seller1);
        product2.setActive(true);
        product2.setFeatured(true);
        productService.createProduct(product2);
        
        Product product3 = new Product();
        product3.setName("Modern Geometric Lippan Art");
        product3.setDescription("Contemporary geometric patterns with mirror accents. Perfect for modern interiors.");
        product3.setPrice(new BigDecimal("2000.00"));
        product3.setStock(5);
        product3.setImageUrl("https://via.placeholder.com/400x400?text=Geometric+Lippan");
        product3.setDimensions("16x16 inches");
        product3.setMaterial("Clay, Mirror, Canvas");
        product3.setCategory(modern);
        product3.setSeller(seller2);
        product3.setActive(true);
        product3.setFeatured(true);
        productService.createProduct(product3);
        
        Product product4 = new Product();
        product4.setName("Mandala Lippan Wall Art");
        product4.setDescription("Intricate mandala design with beautiful mirror work. Handcrafted with love and precision.");
        product4.setPrice(new BigDecimal("2200.00"));
        product4.setStock(6);
        product4.setImageUrl("https://via.placeholder.com/400x400?text=Mandala+Lippan");
        product4.setDimensions("18x18 inches");
        product4.setMaterial("Clay, Mirror, Wood Base");
        product4.setCategory(mandala);
        product4.setSeller(seller2);
        product4.setActive(true);
        productService.createProduct(product4);
        
        Product product5 = new Product();
        product5.setName("Floral Lippan Art");
        product5.setDescription("Beautiful floral patterns with traditional mirror work. Adds elegance to any room.");
        product5.setPrice(new BigDecimal("1600.00"));
        product5.setStock(12);
        product5.setImageUrl("https://via.placeholder.com/400x400?text=Floral+Lippan");
        product5.setDimensions("12x12 inches");
        product5.setMaterial("Clay, Mirror, Wood Base");
        product5.setCategory(traditional);
        product5.setSeller(seller1);
        product5.setActive(true);
        productService.createProduct(product5);
        
        Product product6 = new Product();
        product6.setName("Abstract Modern Lippan");
        product6.setDescription("Abstract design with contemporary appeal. Perfect for art lovers.");
        product6.setPrice(new BigDecimal("2500.00"));
        product6.setStock(4);
        product6.setImageUrl("https://via.placeholder.com/400x400?text=Abstract+Lippan");
        product6.setDimensions("20x20 inches");
        product6.setMaterial("Clay, Mirror, Canvas");
        product6.setCategory(modern);
        product6.setSeller(seller2);
        product6.setActive(true);
        productService.createProduct(product6);
        
        System.out.println("==============================================");
        System.out.println("Sample data initialized successfully!");
        System.out.println("==============================================");
        System.out.println("Admin Login:");
        System.out.println("  Username: admin");
        System.out.println("  Password: admin123");
        System.out.println("----------------------------------------------");
        System.out.println("Seller Login:");
        System.out.println("  Username: seller1 or seller2");
        System.out.println("  Password: seller123");
        System.out.println("----------------------------------------------");
        System.out.println("Customer Login:");
        System.out.println("  Username: customer");
        System.out.println("  Password: customer123");
        System.out.println("==============================================");
    }
}
