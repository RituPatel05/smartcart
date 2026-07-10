package com.smartcart.repository;

import com.smartcart.entity.SubCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SubCategoryRepository extends JpaRepository<SubCategory, Long> {
    boolean existsByNameAndCategoryId(String name, Long categoryId);
    List<SubCategory> findByCategoryId(Long categoryId);
}