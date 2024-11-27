package com.example.demo.Controller;

import com.example.demo.service.ShoppingCartService;
import com.example.demo.model.ShoppingCart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ShoppingCartController {

    @Autowired
    private ShoppingCartService shoppingCartService;

    // View the shopping cart
    @GetMapping("/cart")
    public String viewCart(Model model) {
        ShoppingCart cart = shoppingCartService.getCart();
        model.addAttribute("cart", cart);
        model.addAttribute("totalPrice", cart.getTotalPrice());
        return "cart"; // Thymeleaf template to display the cart
    }

    // Add a product to the cart
    @GetMapping("/cart-add/{id}")
    public String addToCart(@PathVariable Long id) {
        shoppingCartService.addProductToCart(id);
        return "redirect:/cart"; // Redirect back to the cart view
    }
}
