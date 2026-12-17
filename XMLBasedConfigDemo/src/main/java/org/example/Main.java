package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

    //get bean by id
//    OrderService orderService = (OrderService) context.getBean("orderService");

        //get bean by type
//        OrderService order = context.getBean(OrderService.class);

//       OrderService order = context.getBean("orderService",OrderService.class);
////       PaymentService paymentService = context.getBean("paymentService",PaymentService.class);
////       paymentService.pay();
//        order.placeOrder();
        UserService userService =  context.getBean("userService" , UserService.class);
//        System.out.println(userService.getUsername());
        context.close();
    }
}