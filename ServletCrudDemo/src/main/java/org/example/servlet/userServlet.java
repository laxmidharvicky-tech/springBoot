package org.example.servlet;


import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.Service.UserService;
import org.example.model.user;

import java.io.IOException;
import java.util.List;

@WebServlet("/users")
public class userServlet extends HttpServlet {

    private UserService userService = new UserService();
    @Override
    public void doPost(HttpServletRequest request,
                       HttpServletResponse response) throws IOException {
Integer id = Integer.parseInt(request.getParameter("id"));
String name = request.getParameter("name");
String email = request.getParameter("email");
String mobile = request.getParameter("mobile");
if(id == null || name==null || email==null || mobile==null){
    response.setStatus(400);
    response.setContentType("aplication/json");
    response.getWriter().write(
            "message: fields are null"
    );
    return;
}
        user uu = new  user(id,name,email,mobile);
   user createUser =  userService.create(uu);
        response.setStatus(201);
        response.setContentType("aplication/json");
        response.getWriter().write(
                "message: user added successfully"
        );
    }
    @Override
    public void doGet(HttpServletRequest request,
                      HttpServletResponse response) throws IOException {
        String idparam = request.getParameter("id");
        if(idparam == null){
           List<user> users= UserService.getAllUsers();
            response.setStatus(200);
            response.setContentType("aplication/json");
            response.getWriter().write((usersToJson(users)));
            return;
        }

        Integer id;
        try{
            id = Integer.parseInt(idparam);
        }catch(NumberFormatException e){
            response.setStatus(400);
            response.setContentType("aplication/json");
            response.getWriter().write(
                    "message: fields are invalid"
            );
            return;
        }
       user uu = UserService.getUserById(id);
if (uu == null){
    response.setStatus(400);
    response.setContentType("aplication/json");
    return;
}
        response.setStatus(200);
        response.setContentType("aplication/json");
        response.getWriter().write(userToJson(uu));
        return;
    }
    @Override
    public void doPut(HttpServletRequest request,
                      HttpServletResponse response) throws IOException {
String idparam  = request.getParameter("id");
String name = request.getParameter("name");
String email = request.getParameter("email");
String mobile = request.getParameter("mobile");

if(idparam == null || idparam.isEmpty()){
    response.setStatus(400);
    response.setContentType("aplication/json");
    response.getWriter().write("please enter the id of the user");
    return;
}
Integer id;
try{
    id = Integer.parseInt(idparam);
}catch(NumberFormatException e){
    response.setStatus(400);
    response.setContentType("aplication/json");
    response.getWriter().write("please enter the id of the user");
    return;
}
user uu = UserService.updateUser(id,name,email,mobile);
if (uu == null){
    response.setStatus(400);
    response.setContentType("aplication/json");
    response.getWriter().write("user not found ");
    return;
}
response.setStatus(200);
response.setContentType("aplication/json");
response.getWriter().write(userToJson(uu));

    }
    @Override
    public void doDelete(HttpServletRequest request,
                         HttpServletResponse response) throws IOException {
        String idparam = request.getParameter("id");
        if(idparam == null || idparam.isEmpty()){
            response.setStatus(400);
            response.setContentType("aplication/json");
            response.getWriter().write("Id not found");
            return;
        }
        Integer id;
        try{
            id = Integer.parseInt(idparam);
        }catch(NumberFormatException e){
            response.setStatus(400);
            response.setContentType("aplication/json");
            response.getWriter().write("Id not found");
            return;
        }
        boolean delet = UserService.deleted(id);
        if(!delet){
            response.setStatus(400);
            response.setContentType("aplication/json");
            response.getWriter().write("user not found ");
            return;
        }
        response.setStatus(200);
        response.setContentType("aplication/json");
        response.getWriter().write("user deleted successfully");
        return;
    }
    private String userToJson(user uu){
        return "{\n" +
                "    \"id\":" +uu.getId()+",\n" +
                "    \"name\":" +uu.getName()+",\n" +
                "    \"email\":" +uu.getEmail()+",\n" +
                "    \"mobile\":"+uu.getMobile()+"\n" +
                "}";
    }
    private String usersToJson(List<user> users){
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for(int i =0;i<users.size();i++){
            sb.append(userToJson(users.get(i)));
            if(i!=users.size()-1){
                sb.append(",");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
