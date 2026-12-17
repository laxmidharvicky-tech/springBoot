package org.example.Service;

import org.example.model.user;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserService {

    private static Map<Integer, user> userDB ;

    public UserService() {
        userDB = new HashMap<>();
    }

    public user create(user userReq){
        userDB.put(userReq.getId(),userReq);
        return userReq;
    }

    public static List<user> getAllUsers(){
        List<user> users = new ArrayList<>();
        for(user user : userDB.values()){
            users.add(user);
        }
        return users;
    }
    public static user getUserById(Integer id){
        return userDB.getOrDefault(id,null);
    }
    public static user updateUser(Integer id, String name, String email, String mobile) {
        user uu = userDB.get(id);
        if(uu == null){
            return null;
        }
        uu.setName(name);
        uu.setEmail(email);
        uu.setMobile(mobile);
        return uu;
    }
    public static boolean deleted(Integer id){
        if(!userDB.containsKey(id)){
           return false;
        }
        userDB.remove(id);
        return true;
    }
}
