package org.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloController {

    @GetMapping("/")

    public String showHomePage(Model model){
        model.addAttribute("message","Enter your name");
        return "home";
    }
}
