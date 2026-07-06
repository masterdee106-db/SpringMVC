package com.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpServletRequest;

@Controller
public class ContactController {
    @RequestMapping("/contact")
    public String showHome(){
        return "contact";
    }

//    Fetching data from view to controller through
//    request.getParameter.
//    @RequestMapping(path="/processform", method = RequestMethod.POST)
//    public String handleForm(HttpServletRequest request){
//        String email=request.getParameter("email");
//        System.out.println("user email is: "+email);
//        return " ";
//    }

//    Now Will fetch or sent the data through
//    @RequestParam

    @RequestMapping(path = "/processform", method = RequestMethod.POST)
    public String handleForm(@RequestParam("email") String userEmail,
                             @RequestParam("name") String userName,
                             @RequestParam("password") String password, Model model) {
        System.out.println("User Email: "+userEmail);
        System.out.println("User Name: "+userName);
        System.out.println("User Password: "+password);

        // you can process your transactions like you can store these data into database...

        model.addAttribute("email", userEmail);
        model.addAttribute("name", userName);
        model.addAttribute("password", password);
        return "success";

    }
}
