package com.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.commons.CommonsMultipartFile;

import javax.servlet.http.HttpSession;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

@Controller
public class FileUploadController {
    @RequestMapping("/fileform")
    public String showUploadForm(){
        return "fileform";
    }

    @RequestMapping(value = "/uploadimage", method = RequestMethod.POST)
    public String fileUpload(@RequestParam("profile")CommonsMultipartFile file,
                             HttpSession session, Model model) {
        System.out.println("file upload handler...");
        System.out.println(file.getSize());
        System.out.println(file.getContentType());
        System.out.println(file.getName());
        System.out.println(file.getOriginalFilename());
        System.out.println(file.getStorageDescription());

        byte[] data = file.getBytes();
//        We have to save this file to server....
        String path = session.getServletContext().getRealPath("/")
                + "WEB-INF" + File.separator
                + "resources" + File.separator
                + "image" + File.separator
                + file.getOriginalFilename();
        System.out.println(path);
        try {

            String uploadPath = session.getServletContext()
                    .getRealPath("/resources/image/");

            File folder = new File(uploadPath);

            if (!folder.exists()) {
                folder.mkdirs();
            }

            File destination = new File(folder, file.getOriginalFilename());

            file.transferTo(destination);

            model.addAttribute("filename", file.getOriginalFilename());
            model.addAttribute("msg", "Uploaded Successfully");

        } catch (Exception e) {

            e.printStackTrace();
            model.addAttribute("msg", "Upload Failed");

        }

        return "filesuccess";
    }
    }
