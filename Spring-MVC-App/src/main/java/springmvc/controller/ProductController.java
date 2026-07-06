package springmvc.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import springmvc.model.Product;
import springmvc.service.ProductService;

import java.util.List;

@Controller
public class ProductController {
    @Autowired
    ProductService service;

//Home page
    @RequestMapping("/")
    public String home(){
        return "home";
    }
//Open ADD Form
    @GetMapping("/add")
    public String addPage(Model model){
        model.addAttribute("product", new Product());
        return "add";
    }

//    SAVE Product
    @PostMapping("/save")
    public String saveProduct(@ModelAttribute Product product){
        service.save(product);
        return "redirect:/fetch";
    }

//    FETCH All Product

    @GetMapping("/fetch")
    public String fetchProducts(Model model){
    List<Product> products = service.getAll();
    model.addAttribute("products", products);
    return "fetch";
}

//    Open UPDATE Page
    @GetMapping("/update")
    public String update(){
        return "update";
    }

//    UPDATE Product
    @PostMapping("/updateProduct")
    public String updateProduct(@ModelAttribute Product product){
        service.update(product);
        return "redirect:/fetch";
    }

    // Open Delete Page
    @GetMapping("/delete")
    public String deletePage() {

        return "delete";
    }

    // Delete Product
    @PostMapping("/deleteProduct")
    public String deleteProduct(@RequestParam("productId") int id) {

        service.delete(id);

        return "redirect:/fetch";
    }
}
