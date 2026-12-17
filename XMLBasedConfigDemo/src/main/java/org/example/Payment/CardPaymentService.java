package org.example.Payment;

public class CardPaymentService implements PaymentService {
    @Override
    public void pay() {
        System.out.println("Payment done by card");
    }
}
