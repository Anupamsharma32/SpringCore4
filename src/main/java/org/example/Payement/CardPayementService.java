package org.example.Payement;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

@Component
public class CardPayementService implements PaymentService{
    public void pay(){
        System.out.println("Paying via Card");
    }
}
