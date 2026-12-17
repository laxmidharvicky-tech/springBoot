package org.example;

import java.util.List;

public class UserService {
//
//    private List<String> usernames;
//
//
//    public UserService(List<String> usernames) {
//       this.usernames = usernames;
//    }
//    public List<String> getUsername() {
//        return usernames;
//    }
public UserService(){
    System.out.println("UserService called");
}
public void init(){
    System.out.println("post constructor");
}

public void destroy(){
    System.out.println("pre destroy");
}

}
