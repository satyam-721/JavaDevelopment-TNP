package com.satyam.SpringMVC;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String home(){
        return "home";
    }

    @GetMapping("/student")
    public String student(Model model){
        model.addAttribute("name","satyam");
        model.addAttribute("roll","171");
        return "student";
    }



}
