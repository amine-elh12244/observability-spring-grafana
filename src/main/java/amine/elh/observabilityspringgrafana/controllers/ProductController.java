package amine.elh.observabilityspringgrafana.controllers;


import amine.elh.observabilityspringgrafana.entities.Product;
import amine.elh.observabilityspringgrafana.model.Post;
import amine.elh.observabilityspringgrafana.repositories.ProductRepository;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import java.util.List;

@RestController
public class ProductController {

    private  final ProductRepository productRepository;
    private final RestClient restClient;

    public ProductController(ProductRepository productRepository, RestClient.Builder restClient) {
        this.productRepository = productRepository;
        this.restClient = restClient
                .baseUrl("https://jsonplaceholder.typicode.com")
                .build();
    }

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @GetMapping("/posts")
    public List<Post> allPosts() {
        return restClient.get()
                .uri("/posts")
                .retrieve()
                .body(new ParameterizedTypeReference<List<Post>>() {});
    }

}
