package com.example.Market.controller;

import com.example.Market.model.Product;
import com.example.Market.repository.ProductRepository;
import com.example.Market.service.ExternalProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;
    private final ExternalProductService externalProductService;

    public ProductController(ProductRepository productRepository,
                             ExternalProductService externalProductService) {
        this.productRepository = productRepository;
        this.externalProductService = externalProductService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {

        // Valida código de barras
        if (product.getCodebar() == null || product.getCodebar() <= 0) {
            return ResponseEntity.badRequest().build();
        }

        // Valida preço
        if (product.getPrice() == null || product.getPrice() < 0) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(productRepository.save(product));
    }

    // READ ALL
    @GetMapping
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // READ ONE
    @GetMapping("/{codebar}")
    public ResponseEntity<?> getProductById(@PathVariable Long codebar) {
        return productRepository.findById(codebar)
                .map(product -> ResponseEntity.ok(product))
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE
    @PutMapping("/{codebar}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable Long codebar,
            @RequestBody Product updatedProduct) {

        return productRepository.findById(codebar)
                .map(existing -> {
                    existing.setDescription(updatedProduct.getDescription());
                    existing.setValidate(updatedProduct.getValidate());
                    existing.setPrice(updatedProduct.getPrice());
                    existing.setLote(updatedProduct.getLote());
                    return ResponseEntity.ok(productRepository.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE
    @DeleteMapping("/{codebar}")
    public ResponseEntity<Void> deleteProduct(@PathVariable String codebar) {

        if (!productRepository.existsById(Long.valueOf(codebar))) {
            return ResponseEntity.notFound().build();
        }

        productRepository.deleteById(Long.valueOf(codebar));
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/external/{codebar}")
    public Mono<ResponseEntity<Product>> getExternalProduct(@PathVariable String codebar) {

        return externalProductService.fetchProduct(codebar)
                .map(product -> {
                    if (product == null || product.getDescription().isEmpty()) {
                        return ResponseEntity.notFound().build();
                    }
                    return ResponseEntity.ok(product);
                });
    }
}
