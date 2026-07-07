package com.mvc.controller;

import com.mvc.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpServletRequest;

@Controller
public class ContactController {

    //    Use @ModelAttribute in method level for commonData vizualization
    @ModelAttribute
    public void commonDataForModel(Model m){
        m.addAttribute("Header","Welcome to Spring MVC Coding...");
        m.addAttribute("Desc","We'll learn spring mvc");
        System.out.println("Adding common data...");
    }

    @RequestMapping("/contact")
    public String showForm(Model m){
        System.out.println("Creating form...");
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

//    @RequestMapping(path = "/processform", method = RequestMethod.POST)
//    public String handleForm(@RequestParam("email") String userEmail,
//                             @RequestParam("name") String userName,
//                             @RequestParam("password") String password, Model model) {
//        System.out.println("User Email: "+userEmail);
//        System.out.println("User Name: "+userName);
//        System.out.println("User Password: "+password);
//
//        // you can process your transactions like you can store these data into database...
//
//        model.addAttribute("email", userEmail);
//        model.addAttribute("name", userName);
//        model.addAttribute("password", password);
//        return "success";
//
//    }

    @RequestMapping(path = "/processform", method = RequestMethod.POST)
    public String handleForm(@ModelAttribute User user, Model model){
//        Process
        return "success";
    }





}

//@RequestMapping(path = "/processform", method = RequestMethod.POST)
//public String handleForm(@RequestParam(name = "email", required = false) String userEmail,
//                         @RequestParam(name = "name")String userName,
//                         @RequestParam(name = "password")String userPassword, Model model){
//    User user = new User();
//    user.setEmail(userEmail);
//    user.setName(userName);
//    user.setPassword(userPassword);
//    System.out.println(user);
//
//    model.addAttribute("user", user);
//    return "success";
//    }