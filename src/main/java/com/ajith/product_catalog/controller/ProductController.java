package com.ajith.product_catalog.controller;

import com.ajith.product_catalog.model.Product;
import com.ajith.product_catalog.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ProductController {

    @Autowired
    private ProductService productService;

    // ✅ Home page
    @GetMapping("/")
    public String home() {
        return "index";  // index.html
    }

    // ✅ Show Add Product Form
    @GetMapping("/add-product")
    public String addProductForm(Model model) {
        model.addAttribute("product", new Product());
        return "add_product";  // add_product.html
    }

    // ✅ Save Product
    @PostMapping("/addProduct")
    public String saveProduct(@ModelAttribute("product") Product product) {
        productService.saveProduct(product);   // save into DB
        return "redirect:/display-products";  // after save, go to display
    }

    // ✅ Display All Products
    @GetMapping("/display-products")
    public String displayProducts(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "display_products"; // display_products.html
    }
}