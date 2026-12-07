package in.chandan.microservices.product_service.service;

import in.chandan.microservices.product_service.controller.ProductController;
import in.chandan.microservices.product_service.dto.ProductRequest;
import in.chandan.microservices.product_service.dto.ProductResponse;
import in.chandan.microservices.product_service.model.Product;
import in.chandan.microservices.product_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {
    private final ProductRepository productRepository;

    public ProductResponse crateProduct(ProductRequest productRequest){
        Product product = Product.builder()
                .name(productRequest.getName())
                .id(productRequest.getId())
                .description(productRequest.getDescription())
                .price(productRequest.getPrice())
                .build();
        productRepository.save(product);
        log.info("product {} created successfully",product.getId());

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice()
        );
    }

    public List<ProductResponse> getProducts() {
        return productRepository.findAll().stream()
                .map(product -> new ProductResponse(
                        product.getId(),
                        product.getName(),
                        product.getDescription(),
                        product.getPrice()
                ))
                .collect(Collectors.toList());
    }
}
