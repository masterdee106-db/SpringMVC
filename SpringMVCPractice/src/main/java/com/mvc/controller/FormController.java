package com.mvc.controller;

import com.mvc.model.Student;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class FormController {
    @RequestMapping("/complex")
    public String showForm(){
        return "complex_form";
    }

//    This is through @RequestParam

//    @RequestMapping(path = "/handleform", method = RequestMethod.POST)
//    public String formHandler(@RequestParam("name")String name, @RequestParam("id") Long id){
//        System.out.println(name);
//        System.out.println(id);
//        return "success";
//    }

//    Handling Complex form through ModelView

    @RequestMapping(path = "handleform", method = RequestMethod.POST)
    public String formHandler(@ModelAttribute("student")Student student){
//                              ,BindingResult result){
//        if (result.hasErrors()){
//            return "complex_form";
//        }
        System.out.println(student);
        System.out.println(student.getAddress());
        return "success_form";
    }
}
