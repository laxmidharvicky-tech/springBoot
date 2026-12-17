package org.example;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
//@Component
public class CartService implements BeanNameAware, ApplicationContextAware {

    Map<Integer,String> map ;

    public CartService(){
        map = new HashMap<>();
        System.out.println("CartService Constructor called ");
    }


    public void addToCart(){
        System.out.println("add to cart");
    }

    public void start(){
        System.out.println("afterPropertiesSet called ");
        map.put(1,"Vicky");
        map.put(2," rupali");
        map.put(3,"Guduli");
    }

//    @Override
//    public void afterPropertiesSet() throws Exception {
//        System.out.println("afterPropertiesSet called ");
//        map.put(1,"Vicky");
//        map.put(2," rupali");
//        map.put(3,"Guduli");
//    }
    public String getValue(int id){
        return map.get(id);
    }
//    @PostConstruct
//    public void start2(){
//        System.out.println("afterPropertiesSet called ");
//        map.put(1,"Vicky");
//        map.put(2," rupali");
//        map.put(3,"Guduli");
//    }

    @Override
    public void setBeanName(String name) {
        System.out.println("Bean name is "+name);
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
    System.out.println("Application contect name is: "+ applicationContext.getClass());
    }

//    @Override
//    public void destroy() throws Exception {
//        map.clear();
//        System.out.println("afterDestroy called ");
//    }

//    public void stop(){
//        map.clear();
//        System.out.println("bean is getting destroyed");
//    }

    @PreDestroy
    public void stop(){
        map.clear();
        System.out.println("bean is getting destroyed");
    }
}
