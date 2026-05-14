package com.re.btth.controller;

import com.re.btth.model.entity.Product;
import com.re.btth.repository.ProductRepository;
import com.re.btth.service.ProductSerivice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductSerivice productSerivice;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("products", productSerivice.findAll());

        return "products/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("product", new Product());

        return "products/add";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Product product) {
        productSerivice.save(product);

        return "redirect:/products";
    }

    @GetMapping("/search")
    public String search(@RequestParam("keyword") String keyword, Model model) {
        model.addAttribute("products", productSerivice.search(keyword));

        model.addAttribute("keyword", keyword);

        return "products/list";
    }

    @GetMapping("/min-price")
    public String minPrice(@RequestParam("price") double price, Model model) {
        model.addAttribute("products", productSerivice.findMinPrice(price));

        return "products/list";
    }
}
