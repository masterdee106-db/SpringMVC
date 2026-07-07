package com.mvc.reg.controller;

import com.mvc.reg.model.User;
import com.mvc.reg.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class UserController {
    @Autowired
    private UserService service;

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

    @RequestMapping(path = "/processform", method = RequestMethod.POST)
    public String handleForm(@ModelAttribute ("user") User user, Model model){
        System.out.println(user);
        if (user.getName().isBlank()){
            return "redirect:/contact";
        }
        int createdUser=this.service.createUser(user);
        model.addAttribute("msg","User Created with Id: "+createdUser);
        return "success";
    }
}
