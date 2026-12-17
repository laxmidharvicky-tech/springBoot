package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
public class OrderService {

    @Autowired
     PaymentService paymentService;

//    public OrderService(PaymentService paymentService) {
//
//        this.paymentService = paymentService;
//    }

    public void CreateOrder(){
        paymentService.pay();
        getOrderDitails();
            System.out.println("Order Created");
    }
    public void getOrderDitails(){

        System.out.println("get order ditails");
    }
}
