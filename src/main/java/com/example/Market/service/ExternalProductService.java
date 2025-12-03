package com.example.Market.service;

import com.example.Market.model.Product;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.LocalDate;

@Service
public class ExternalProductService {

    private final WebClient webClient;

    public ExternalProductService() {
        this.webClient = WebClient.builder()
                .baseUrl("https://world.openfoodfacts.org/api/v0/product/")
                .build();
    }

    public Mono<Product> fetchProduct(String barcode) {
        return webClient.get()
                .uri(barcode + ".json")
                .retrieve()
                .bodyToMono(JsonNode.class)
                .map(json -> {

                    JsonNode productData = json.get("product");

                    if (productData == null) {
                        return null;
                    }

                    Product product = new Product();
                    product.setCodebar(Long.valueOf(barcode));
                    product.setDescription(productData.path("product_name").asText(""));
                    product.setLote(productData.path("brands").asText(""));

                    // Validade pode existir como campo "expiration_date"
                    String expiration = productData.path("expiration_date").asText("");
                    if (!expiration.isEmpty()) {
                        try {
                            product.setValidate(LocalDate.parse(expiration));
                        } catch (Exception e) {
                            product.setValidate(null);
                        }
                    }

                    product.setPrice(0f); // usuário preencherá

                    return product;
                });
    }
}