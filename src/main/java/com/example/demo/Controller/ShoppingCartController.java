package com.example.demo.Controller;

import com.example.demo.service.AddToCartFacade;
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
    @Autowired
    private AddToCartFacade addToCartFacade;

    // View the shopping cart
    @GetMapping("/cart")
    public String viewCart(Model model) {
        ShoppingCart cart = shoppingCartService.getCart();
        model.addAttribute("cart", cart);
        model.addAttribute("totalPrice", cart.getTotalPrice());
        model.addAttribute("originalTotalPrice", cart.getOriginalTotalPrice());
        model.addAttribute("voucherApplied", cart.isVoucherApplied());
        model.addAttribute("voucherDiscount", shoppingCartService.getVoucherDiscountPercentage());

        return "cart"; // Thymeleaf template to display the cart
    }

    // Add a product to the cart
//    @GetMapping("/cart-add/{id}")
//    public String addToCart(@PathVariable Long id) {
//        shoppingCartService.addProductToCart(id);
//        return "redirect:/cart"; // Redirect back to the cart view
//    }
//}


    // Add a product to the cart
    @GetMapping("/cart-add/{id}")
    public String addToCart(@PathVariable Long id, Model model) {
        try {
            // Call AddToCartFacade to add product to the cart
            ShoppingCart updatedCart = addToCartFacade.addToCart(id);

            // If successful, redirect to the cart page
            model.addAttribute("cart", updatedCart);
            model.addAttribute("totalPrice", updatedCart.getTotalPrice());

            return "redirect:/cart"; // Redirect after adding

        } catch (IllegalStateException e) {
            // If the product is sold out, add error message and redirect to product detail
            model.addAttribute("error", "Product is sold out");
            return "redirect:/product-detail/" + id; // Redirect to product detail page
        }
    }
    // Apply a voucher to the cart
    @GetMapping("/cart/voucher")
    public String applyVoucher() {
        shoppingCartService.applyVoucher();
        return "redirect:/cart"; // Redirect after adding
    }

    // Remove the voucher from the cart
    @GetMapping("/cart/remove-voucher")
    public String removeVoucher() {
        shoppingCartService.removeVoucher();
        return "redirect:/cart"; // Redirect after adding
    }
    @GetMapping("/cart/dollar")
    public String switchToDollar() {
        shoppingCartService.switchToDollar();
        return "redirect:/cart";
    }

    @GetMapping("/cart/eur")
    public String switchToEuro() {
        shoppingCartService.switchToEuro();
        return "redirect:/cart";
    }


}
