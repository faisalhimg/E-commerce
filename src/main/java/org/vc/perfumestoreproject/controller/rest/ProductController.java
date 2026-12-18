package org.vc.perfumestoreproject.controller.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.vc.perfumestoreproject.entity.Product;
import org.vc.perfumestoreproject.service.ProductService;

import java.util.List;



@RestController()
@RequestMapping("/api")
public class ProductController {

    private final ProductService productService;

    ProductController(ProductService productService){
        this.productService = productService;
    }

    //POST: Add product
    @PostMapping("/products")
    public Product addProduct(@RequestBody Product product){
        return productService.addProduct(product);
    }

    //POST: Add bulk products
    @PostMapping("/products/bulk")
    public List<Product> addProducts(@RequestBody List<Product> products){
        return productService.addProducts(products);
    }

    //GET: Display all product
    @GetMapping("/products")
    public List<Product> getAllProduct(){
        return productService.getAllProduct();
    }

    //GET: one product
    @GetMapping("/products/{id}")
    public Product getProduct(@PathVariable Long id){
        return productService.getProduct(id);
    }

    //UPDATE: one product
    @PutMapping("/products/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product updateProduct)
    {
        Product product = productService.getProduct(id);
        productService.updateProduct(id, updateProduct);

        return ResponseEntity.ok(product);
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<Void> deleteProduct1(@PathVariable Long id){
        productService.removeProduct(id);

        return ResponseEntity.noContent().build();
    }

}
