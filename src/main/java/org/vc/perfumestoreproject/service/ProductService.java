package org.vc.perfumestoreproject.service;

import org.springframework.stereotype.Service;
import org.vc.perfumestoreproject.entity.Product;
import org.vc.perfumestoreproject.repository.ProductRepository;

import java.util.List;

/**
 * @author Faisal Ibrahim
 * @version 1.0
 * @license Faisal Ibrahim Digital
 * @email faisalhimg@gmail.com
 * @since 2026-12-11
 */

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    //Add product
    public Product addProduct(Product product){
        return productRepository.save(product);
    }

    //Add bulk product
    public List<Product> addProducts(List<Product> products){
        return productRepository.saveAll(products);
    }

    //Get all products
    public List<Product> getAllProduct(){
        return productRepository.findAll();
    }

    //Get one product
    public Product getProduct(Long id){
        return productRepository.findById(id).orElseThrow(()-> new RuntimeException("Product Not found"));
    }

    //Update product
    public void updateProduct(Long id, Product updateProduct){
        Product product = getProduct(id);

        product.setName(updateProduct.getName());
        product.setDescription(updateProduct.getDescription());
        product.setPrice(updateProduct.getPrice());
        product.setStockQuantity(updateProduct.getStockQuantity());

        productRepository.save(product);
    }

    //Remove Product
//    public void removeProduct1(Long id){
//        if (!productRepository.existsById(id)){
//            throw new RuntimeException("No Product Found");
//        }
//        productRepository.deleteById(id);
//    }

    //Remove Product by removing
    public void removeProduct(Long id){
        Product product = getProduct(id);
        productRepository.delete(product);
    }
}
