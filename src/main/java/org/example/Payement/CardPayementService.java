package org.example.Payement;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

@Component
@Qualifier
public class CardPayementService implements PaymentService{
    public void pay(){
        System.out.println("Paying via Card");
    }
}
