




package com.HCL.Sujith.Controller;


import com.HCL.Sujith.Model.Product;
import com.HCL.Sujith.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
        import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.HashMap;
import java.util.Map;

//dependency is obkect another class need
@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @PostMapping
    public ResponseEntity<?> save(@Valid @RequestBody Product product, BindingResult result){

        if(result.hasErrors()){
            Map<String, String> errors = new HashMap<>();
            result.getFieldErrors().forEach(error->{
                errors.put(error.getField(), error.getDefaultMessage());
            });

            return ResponseEntity.badRequest().body(errors);
        }

        Product savedProduct = productRepository.save(product);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
    }


    //getall the data
    @GetMapping
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    //get by id
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Integer id) {
        return productRepository.findById(id).orElse(null);
    }

    //update
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Integer id, @RequestBody Product product) {

        Product existingProduct = productRepository.findById(id).orElse(null);

        if(existingProduct == null) {
            return null;
        }
        existingProduct.setName(product.getName());
        existingProduct.setQty(product.getQty());
        existingProduct.setPrice(product.getPrice());
        return productRepository.save(existingProduct);
    }

    @DeleteMapping("/{id}")
    public String deleteProductById(@PathVariable Integer id) {
        Product existingProduct = productRepository.findById(id).orElse(null);

        if(existingProduct == null) {
            return "product not found";
        }
        productRepository.delete(existingProduct);
        return "product deleted";

    }
    @PatchMapping("/{id}")
    public Product patchProduct(@PathVariable Integer id,
                                @RequestBody Product product) {

        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Product not found"));

        if (product.getName() != null) {
            if (product.getName().isBlank()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "Product name cannot be empty");
            }
            existingProduct.setName(product.getName());
        }

        if (product.getQty() != null) {
            if (product.getQty() < 0) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "Quantity cannot be negative");
            }
            existingProduct.setQty(product.getQty());
        }

        if (product.getPrice() != null) {
            if (product.getPrice() < 0) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "Price cannot be negative");
            }
            existingProduct.setPrice(product.getPrice());
        }

        return productRepository.save(existingProduct);
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, String>> handleException(
            ResponseStatusException ex) {

        Map<String, String> errors = new HashMap<>();

        errors.put("message", ex.getReason());

        return ResponseEntity
                .status(ex.getStatusCode())
                .body(errors);
    }

}