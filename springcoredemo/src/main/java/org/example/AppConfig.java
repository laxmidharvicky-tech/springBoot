package org.example;

import org.example.Payment.CardPayment;
import org.example.Payment.Paymentservice;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("org.example")
public class AppConfig {
    @Bean
public User createUser(){
    return new User("admin","admin");
}
@Bean
    public CartService createCartService(){
        return new CartService();
}

@Bean
    public Paymentservice createPaymentservice(){
        return new CardPayment();
        }
        @Bean
    public Orderservice createOrderservice(Paymentservice paymentservice){

         return new Orderservice();

        }
}

