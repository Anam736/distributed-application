package com.example.demo.Controller;

import java.math.BigDecimal;

import com.example.demo.model.OrderModel;
import com.example.demo.service.OrderAdapter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class OrderController {
    private final OrderAdapter orderAdapter;  // ✅ Make it final for better practice

    @Autowired
    public OrderController(OrderAdapter orderAdapter) {  // ✅ Use lowercase 'o' consistently
        this.orderAdapter = orderAdapter;                // ✅ Correct assignment
    }


    @PostMapping("/checkout")
    public String checkout(@RequestParam("totalPrice") BigDecimal totalPrice, Model model) {
        OrderModel order = orderAdapter.finalizeOrder(totalPrice);  // ✅ No more NullPointerException
        model.addAttribute("order", order);
        return "order-success";
    }
}

