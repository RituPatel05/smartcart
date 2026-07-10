package com.smartcart.service;

import com.smartcart.entity.SubCategory;
import java.util.List;

public interface SubCategoryService {
    SubCategory save(SubCategory subCategory);
    List<SubCategory> getAll();
    SubCategory getById(Long id);
    void delete(Long id);
    List<SubCategory> getByCategoryId(Long categoryId);
}