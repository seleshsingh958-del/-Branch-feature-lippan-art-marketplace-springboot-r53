package com.lippanart.ecommerce.controller;

import com.lippanart.ecommerce.model.Category;
import com.lippanart.ecommerce.model.Order;
import com.lippanart.ecommerce.model.Product;
import com.lippanart.ecommerce.model.User;
import com.lippanart.ecommerce.service.CategoryService;
import com.lippanart.ecommerce.service.OrderService;
import com.lippanart.ecommerce.service.ProductService;
import com.lippanart.ecommerce.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/seller")
@PreAuthorize("hasRole('SELLER')")
@RequiredArgsConstructor
public class SellerController {
    
    private final ProductService productService;
    private final OrderService orderService;
    private final CategoryService categoryService;
    private final UserService userService;
    
    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        User seller = userService.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Seller not found"));
        
        List<Product> products = productService.getProductsBySeller(seller);
        List<Order> orders = orderService.getOrdersBySellerId(seller.getId());
        
        long totalProducts = products.size();
        long activeProducts = products.stream().filter(Product::isActive).count();
        long totalOrders = orders.size();
        
        BigDecimal totalRevenue = orders.stream()
                .filter(order -> order.getStatus() == Order.OrderStatus.DELIVERED)
                .flatMap(order -> order.getOrderItems().stream())
                .filter(item -> item.getProduct().getSeller().getId().equals(seller.getId()))
                .map(item -> item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        model.addAttribute("totalProducts", totalProducts);
        model.addAttribute("activeProducts", activeProducts);
        model.addAttribute("totalOrders", totalOrders);
        model.addAttribute("totalRevenue", totalRevenue);
        model.addAttribute("recentProducts", products);
        model.addAttribute("recentOrders", orders);
        
        return "seller/dashboard";
    }
    
    @GetMapping("/products")
    public String products(Authentication authentication, Model model) {
        User seller = userService.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Seller not found"));
        
        List<Product> products = productService.getProductsBySeller(seller);
        model.addAttribute("products", products);
        
        return "seller/products";
    }
    
    @GetMapping("/products/new")
    public String newProductForm(Model model) {
        List<Category> categories = categoryService.getAllCategories();
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categories);
        return "seller/product-form";
    }
    
    @PostMapping("/products")
    public String createProduct(
            @Valid @ModelAttribute Product product,
            BindingResult result,
            Authentication authentication,
            RedirectAttributes redirectAttributes,
            Model model) {
        
        if (result.hasErrors()) {
            List<Category> categories = categoryService.getAllCategories();
            model.addAttribute("categories", categories);
            return "seller/product-form";
        }
        
        try {
            User seller = userService.findByUsername(authentication.getName())
                    .orElseThrow(() -> new RuntimeException("Seller not found"));
            
            product.setSeller(seller);
            productService.createProduct(product);
            redirectAttributes.addFlashAttribute("success", "Product created successfully");
            return "redirect:/seller/products";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/seller/products/new";
        }
    }
    
    @GetMapping("/products/{id}/edit")
    public String editProductForm(
            @PathVariable Long id,
            Authentication authentication,
            Model model,
            RedirectAttributes redirectAttributes) {
        
        User seller = userService.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Seller not found"));
        
        Product product = productService.getProductById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        
        if (!product.getSeller().getId().equals(seller.getId())) {
            redirectAttributes.addFlashAttribute("error", "Unauthorized access");
            return "redirect:/seller/products";
        }
        
        List<Category> categories = categoryService.getAllCategories();
        model.addAttribute("product", product);
        model.addAttribute("categories", categories);
        
        return "seller/product-form";
    }
    
    @PostMapping("/products/{id}")
    public String updateProduct(
            @PathVariable Long id,
            @Valid @ModelAttribute Product product,
            BindingResult result,
            Authentication authentication,
            RedirectAttributes redirectAttributes,
            Model model) {
        
        if (result.hasErrors()) {
            List<Category> categories = categoryService.getAllCategories();
            model.addAttribute("categories", categories);
            return "seller/product-form";
        }
        
        try {
            User seller = userService.findByUsername(authentication.getName())
                    .orElseThrow(() -> new RuntimeException("Seller not found"));
            
            Product existingProduct = productService.getProductById(id)
                    .orElseThrow(() -> new RuntimeException("Product not found"));
            
            if (!existingProduct.getSeller().getId().equals(seller.getId())) {
                redirectAttributes.addFlashAttribute("error", "Unauthorized access");
                return "redirect:/seller/products";
            }
            
            product.setId(id);
            product.setSeller(seller);
            productService.updateProduct(product);
            redirectAttributes.addFlashAttribute("success", "Product updated successfully");
            return "redirect:/seller/products";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/seller/products/" + id + "/edit";
        }
    }
    
    @PostMapping("/products/{id}/delete")
    public String deleteProduct(
            @PathVariable Long id,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {
        
        try {
            User seller = userService.findByUsername(authentication.getName())
                    .orElseThrow(() -> new RuntimeException("Seller not found"));
            
            Product product = productService.getProductById(id)
                    .orElseThrow(() -> new RuntimeException("Product not found"));
            
            if (!product.getSeller().getId().equals(seller.getId())) {
                redirectAttributes.addFlashAttribute("error", "Unauthorized access");
                return "redirect:/seller/products";
            }
            
            productService.deleteProduct(id);
            redirectAttributes.addFlashAttribute("success", "Product deleted successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        
        return "redirect:/seller/products";
    }
    
    @GetMapping("/orders")
    public String orders(Authentication authentication, Model model) {
        User seller = userService.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Seller not found"));
        
        List<Order> orders = orderService.getOrdersBySellerId(seller.getId());
        model.addAttribute("orders", orders);
        
        return "seller/orders";
    }
}
