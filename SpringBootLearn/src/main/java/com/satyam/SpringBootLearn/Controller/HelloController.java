package com.satyam.SpringBootLearn.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController     // THis class handle HTTP request Equivalent to :
                    //@Controller + @ResponseBody
public class HelloController {

    @GetMapping("/")
    public String home(){
        System.out.println("Spring Home");
        return "Welcome To SPRING Port";
    }

    @GetMapping("/about")
    public String about(){
        System.out.println("About Page Triggered");
        return "This is About page";
    }

    @GetMapping("/dashboard")
    public String dashBoard(){
        return " <h1> <u><i>DashBoard</i></u></h1> ";
    }


}
