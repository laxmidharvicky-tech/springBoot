package org.example;


import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class PaymentSrevice {
    OrderService orderService;
    public PaymentSrevice(OrderService orderService) {
        this.orderService = orderService;
    }
    public void pay(){
        System.out.println("pay");
    }
}
