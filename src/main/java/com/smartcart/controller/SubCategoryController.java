package com.smartcart.controller;

import com.smartcart.entity.SubCategory;
import com.smartcart.service.CategoryService;
import com.smartcart.service.SubCategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/subcategories")
public class   SubCategoryController {

    @Autowired
    private SubCategoryService subCategoryService;

    @Autowired
    private CategoryService categoryService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("subcategories", subCategoryService.getAll());
        return "subcategory-list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("subCategory", new SubCategory());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "subcategory-form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("subCategory") SubCategory subCategory,
                       BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAllCategories());
            return "subcategory-form";
        }
        subCategoryService.save(subCategory);
        return "redirect:/subcategories";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("subCategory", subCategoryService.getById(id));
        model.addAttribute("categories", categoryService.getAllCategories());
        return "subcategory-form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        subCategoryService.delete(id);
        return "redirect:/subcategories";
    }

    @GetMapping("/by-category/{categoryId}")
    @ResponseBody
    public List<Map<String, Object>> getSubCategoriesByCategory(@PathVariable Long categoryId) {
        List<SubCategory> subCategories = subCategoryService.getByCategoryId(categoryId);
        return subCategories.stream()
                .map(sub -> Map.of("id", (Object) sub.getId(), "name", (Object) sub.getName()))
                .collect(Collectors.toList());
    }
}