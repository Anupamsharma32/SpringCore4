package org.example;

import org.springframework.stereotype.Component;

@Component
public class OrderService {
    private PaymentService paymentService;
    
    public void placeOrder(){
        paymentService.pay();
        System.out.println("Order is placed");
    }

}
