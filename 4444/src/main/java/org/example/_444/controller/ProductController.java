package org.example._444.controller;

import org.example._444.model.Product;
import org.example._444.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ProductController {

    @Autowired
    ProductService productService;

    @GetMapping("/products")
    public String products(Model model){

        model.addAttribute("products", productService.getAll());

        return "products";
    }

    @GetMapping("/add")
    public String addPage(Model model){

        model.addAttribute("product", new Product());

        return "add-product";
    }

    @PostMapping("/save")
    public String save(Product product){

        productService.add(product);

        return "redirect:/products";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable int id, Model model){

        model.addAttribute("product", productService.findById(id));

        return "edit-product";
    }

    @PostMapping("/update")
    public String update(Product product){

        productService.delete(product.getId());
        productService.add(product);

        return "redirect:/products";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id){

        productService.delete(id);

        return "redirect:/products";
    }
}