package amine.elh.observabilityspringgrafana;

import amine.elh.observabilityspringgrafana.entities.Product;
import amine.elh.observabilityspringgrafana.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;

@SpringBootApplication
public class ObservabilitySpringGrafanaApplication {

    public static void main(String[] args) {
        SpringApplication.run(ObservabilitySpringGrafanaApplication.class, args);
    }

    @Bean
    public RestClient.Builder restClientBuilder() {
        return RestClient.builder();
    }

    @Bean
    CommandLineRunner commandLineRunner(ProductRepository productRepository) {
        return args -> {
            productRepository.save(Product.builder()
                    .name("Computer")
                    .price(20000.0)
                    .build());
            productRepository.save(Product.builder()
                    .name("Printer")
                    .price(3000.0)
                    .build());
            productRepository.save(Product.builder()
                    .name("Phone")
                    .price(1000.0)
                    .build());
            productRepository.save(Product.builder()
                    .name("Mouse")
                    .price(50.0)
                    .build());
            productRepository.save(Product.builder()
                    .name("Keyboard")
                    .price(100.0)
                    .build());
            productRepository.save(Product.builder()
                    .name("USB Key")
                    .price(20.0)
                    .build());

            productRepository.findAll().forEach(System.out::println);
        };
    }

}
