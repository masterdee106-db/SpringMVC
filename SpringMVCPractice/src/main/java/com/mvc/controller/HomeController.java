package com.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Controller
public class HomeController {
    @RequestMapping("/home")
    public String home(Model model){
        System.out.println("This is home url...");
        model.addAttribute("name", "Deepan Behera");
        model.addAttribute("age", 25);

        List<String> bankAccount= new ArrayList<String>();
        bankAccount.add("Bank of India");
        bankAccount.add("Axis Bank");
        bankAccount.add("Bank Of Baroda");
        bankAccount.add("HDFC");

        model.addAttribute("bank",bankAccount);
        return "index";
    }

    @RequestMapping("/help")
    public ModelAndView help(){
        System.out.println("this is help controller through modelAndView...");

//        Creating ModelAndView Object
        ModelAndView modelAndView=new ModelAndView();

//        List of Marks:
        List<Integer> marks=new ArrayList<Integer>();
        marks.add(24);
        marks.add(55);
        marks.add(89);
        marks.add(44);
        marks.add(90);


//        Setting the Data
        modelAndView.addObject("name","Deepan Behera");
        modelAndView.addObject("phoneNo","7205030540");
        LocalDateTime now = LocalDateTime.now();
        modelAndView.addObject("time", now);
        modelAndView.addObject("m",marks);

//        Setting the view name
        modelAndView.setViewName("help");
        return modelAndView;
    }
}
