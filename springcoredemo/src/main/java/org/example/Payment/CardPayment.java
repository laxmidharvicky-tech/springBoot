package org.example.Payment;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

//@Component
@Qualifier("cp")
public class CardPayment  implements Paymentservice {
    @Override
    public void pay() {
        System.out.println("Paying via card");
    }
}
