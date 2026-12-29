package org.example.Payement;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class UpiPaymenet implements PaymentService{
    public void pay(){
        System.out.println("Paying via Upi");
    }
}
