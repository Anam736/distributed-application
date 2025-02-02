package com.example.demo.Controller;

import com.example.demo.service.OrderFacade;
import com.example.demo.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class OrderController {
    @Autowired
    private OrderFacade orderFacade;
    @Autowired
    private OrderService orderService;

    @PostMapping("/checkout")
    public String checkout(Model model) {
        // Call the service to finalize the order
        String orderConfirmation = orderFacade.placeOrder();

        // Add confirmation details to the model
        model.addAttribute("orderConfirmation", orderConfirmation);

        // Redirect to the order success page
        return "order-success";
    }
}
