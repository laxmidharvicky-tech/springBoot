package org.example.Payment;

import jdk.swing.interop.SwingInterOpUtils;

public class UPIPaymentService implements PaymentService {
    @Override
    public void pay() {
        System.out.println("Payment done by upi");
    }
}
