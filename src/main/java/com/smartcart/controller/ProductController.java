package com.smartcart.controller;

import com.smartcart.entity.Product;
import com.smartcart.service.CategoryService;
import com.smartcart.service.ProductService;
import com.smartcart.service.SubCategoryService;
import com.smartcart.util.FileUploadUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

@Controller
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private SubCategoryService subCategoryService;

    @Autowired
    private CategoryService categoryService;

    @Value("${file.upload-dir}")
    private String uploadDir;

    @GetMapping("/products")
    public String listProducts(@RequestParam(value = "keyword", required = false) String keyword,
                               @RequestParam(value = "categoryId", required = false) Long categoryId,
                               @RequestParam(value = "page", defaultValue = "0") int page,
                               Model model) {
        int pageSize = 8;
        Page<Product> productPage;

        if (categoryId != null) {
            productPage = productService.getProductsByCategory(categoryId, page, pageSize);
        } else {
            productPage = productService.getProductsPage(keyword, page, pageSize);
        }

        model.addAttribute("products", productPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", productPage.getTotalPages());
        model.addAttribute("keyword", keyword);
        model.addAttribute("categoryId", categoryId);
        return "product-list";
    }

    @GetMapping("/products/view/{id}")
    public String viewProduct(@PathVariable Long id, Model model) {
        model.addAttribute("product", productService.getProductById(id));
        return "product-detail";
    }

    @GetMapping("/products/add")
    public String showAddForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "product-form";
    }

    @PostMapping("/products/save")
    public String saveProduct(@Valid @ModelAttribute("product") Product product,
                              BindingResult result,
                              @RequestParam("imageFile") MultipartFile imageFile,
                              Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAllCategories());
            return "product-form";
        }
        try {
            if (!imageFile.isEmpty()) {
                String savedFileName = FileUploadUtil.saveFile(uploadDir, imageFile);
                product.setImageUrl(savedFileName);
            } else if (product.getId() != null) {
                // Editing without a new image: keep the old one
                Product existingProduct = productService.getProductById(product.getId());
                if (existingProduct != null) {
                    product.setImageUrl(existingProduct.getImageUrl());
                }
            }
            productService.saveProduct(product);
        } catch (IOException e) {
            model.addAttribute("categories", categoryService.getAllCategories());
            model.addAttribute("errorMessage", "Image upload failed.");
            return "product-form";
        }
        return "redirect:/products";
    }

    @GetMapping("/products/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Product product = productService.getProductById(id);
        model.addAttribute("product", product);
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("selectedCategoryId", product.getSubCategory().getCategory().getId());
        return "product-form";
    }

    @GetMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "redirect:/products";
    }
}