package com.electronics.controller;

import com.electronics.entity.*;
import com.electronics.service.OrderService;
import com.electronics.service.ProductService;
import com.electronics.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private ProductService productService;

    @Autowired
    private UserService userService;

    @PostMapping("/create")
    public String createOrder(@RequestParam Long productId,
                              @RequestParam Integer quantity,
                              Authentication authentication,
                              RedirectAttributes redirectAttributes) {
        try {
            String email = authentication.getName();
            User user = userService.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            Product product = productService.getProductById(productId)
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            // Check stock availability
            if (product.getStockQuantity() < quantity) {
                redirectAttributes.addFlashAttribute("error", "Insufficient stock available!");
                return "redirect:/products/" + productId;
            }

            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(product);
            orderItem.setQuantity(quantity);

            List<OrderItem> orderItems = new ArrayList<>();
            orderItems.add(orderItem);

            orderService.createOrder(user, orderItems);

            redirectAttributes.addFlashAttribute("success", "Order placed successfully!");
            return "redirect:/orders/my";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to place order: " + e.getMessage());
            return "redirect:/products/" + productId;
        }
    }

    @GetMapping("/my")
    public String myOrders(Model model, Authentication authentication) {
        String email = authentication.getName();
        User user = userService.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        model.addAttribute("orders", orderService.getUserOrders(user.getId()));
        model.addAttribute("pageTitle", "My Orders - ElectroRepair");
        return "orders/my";
    }
}