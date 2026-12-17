package org.example;

import org.springframework.beans.factory.BeanNameAware;
import org.springframework.stereotype.Component;

//@Component
public class UserService implements BeanNameAware {

    @Override
    public void setBeanName(String name) {
        System.out.println("Bean name is "+name);
    }

    public UserService(){
        System.out.println("User service Constructor is called");
    }
}
