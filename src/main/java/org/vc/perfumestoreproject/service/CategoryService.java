package org.vc.perfumestoreproject.service;

import org.springframework.stereotype.Service;
import org.vc.perfumestoreproject.entity.Category;
import org.vc.perfumestoreproject.entity.Product;
import org.vc.perfumestoreproject.repository.CategoryRepository;
import org.vc.perfumestoreproject.repository.ProductRepository;

import java.util.List;


@Service
public class CategoryService {
    //Instantiate an object of categoryRepository
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public CategoryService(CategoryRepository categoryRepository,
                           ProductRepository productRepository)
    {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    //Add Category
    public Category addCategory(Category category){
     return categoryRepository.save(category);
    }

    //Get All Category
    public List<Category> getAllCategories(){
        return categoryRepository.findAll();
    }

    //Get One Category
    public Category getCategory(Long id){
        return categoryRepository.findById(id).orElseThrow(()-> new RuntimeException("No Category found"));
    }

    //Update Category
    public Category updateCategory(Long id,Category updatedCategory){
        Category category = getCategory(id);

        category.setName(updatedCategory.getName());
        category.setDescription(updatedCategory.getDescription());
        return categoryRepository.save(category);
    }

    //Remove Category
    public void deleteCategory(Long id){
        Category category = getCategory(id);
        //Prevent category from deleting if category has products
        if(productRepository.existsByCategory(category)){
            throw new RuntimeException("Cannot delete category because products exists in this category");
        }

        categoryRepository.deleteById(id);
    }
}
