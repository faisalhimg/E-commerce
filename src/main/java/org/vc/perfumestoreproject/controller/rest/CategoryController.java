package org.vc.perfumestoreproject.controller.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.vc.perfumestoreproject.entity.Category;
import org.vc.perfumestoreproject.service.CategoryService;

import java.util.List;

/**
 * @author Faisal Ibrahim
 * @version 1.0
 * @license Faisal Ibrahim Digital
 * @email faisalhimg@gmail.com
 * @since 2026-12-11
 */
@RestController()
@RequestMapping("/api")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService){
        this.categoryService = categoryService;
    }

    //POST: Add Category
    @PostMapping("/category")
    public Category addCategory(@RequestBody Category category){
        return categoryService.addCategory(category);
    }

    //GET: Display all categories
    @GetMapping("/category")
    public List<Category> getAllCategories(){
        return categoryService.getAllCategories();
    }

    //GET: one category
    @GetMapping("/category/{id}")
    public Category getCategory(@PathVariable Long id){
        return categoryService.getCategory(id);
    }

    //PUT: update category
    @PutMapping("/category/{id}")
    public ResponseEntity<Category> updateCategory(@PathVariable Long id, Category updatedCategory){
        Category category = categoryService.updateCategory(id, updatedCategory);
        return ResponseEntity.ok(category);
    }

    //DELETE: Remove category
    @DeleteMapping("/category/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id){
        categoryService.deleteCategory(id);

        return ResponseEntity.noContent().build();
    }

}
