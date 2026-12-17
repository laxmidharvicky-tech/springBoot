package org.example;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
//@Lazy
public class OrderService {

    PaymentSrevice paymentSrevice;
    public OrderService(@Lazy PaymentSrevice paymentSrevice) {
        this.paymentSrevice = paymentSrevice;
    System.out.println("OrderService created");
    }

    public void placeOrder() {
        paymentSrevice.pay();
        System.out.println("Order placed");
    }
//    public OrderService() {
//        System.out.println("OrderService created");
//    }
}
