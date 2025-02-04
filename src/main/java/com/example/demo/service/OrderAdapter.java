package com.example.demo.service;

import com.example.demo.model.OrderModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class OrderAdaptorService {
    private OrderFacade orderFacade;
    private EmailService eMailService;

    @Autowired
    public OrderAdaptorService(OrderFacade orderFacade, EmailService eMailService) {
        this.orderFacade = orderFacade;
        this.eMailService = eMailService;
    }

    public OrderModel finalizeOrder(BigDecimal totalPrice) {
        OrderModel order = orderFacade.finalizeOrder(totalPrice);  // Finalize order using the facade
        eMailService.sendEMail((Integer.toString( order.getUserId())));  // Send email using EMailService
        return order;
    }

    }

