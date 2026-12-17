package org.example;

import org.example.Payment.Paymentservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

//@Component
public class Orderservice {


    private Paymentservice paymentservice;


  //  public Orderservice( Paymentservice paymentservice){

    //    this.paymentservice = paymentservice;
//}

@Autowired
    public void setPaymentservice(Paymentservice paymentservice) {
        this.paymentservice = paymentservice;
    }

    public void Orderplace(){
        paymentservice.pay();
        System.out.println("Orderplace");
    }
}
