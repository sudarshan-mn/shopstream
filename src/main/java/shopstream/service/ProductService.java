package shopstream.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import shopstream.dto.ProductRequest;
import shopstream.dto.ProductResponse;
import shopstream.entity.Product;
import shopstream.exception.ProductNotFoundException;
import shopstream.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    private Product mapToEntity(ProductRequest request) {

        Product product = new Product();

        product.setName(request.name());
        product.setDescription(request.description());
        product.setPrice(request.price());
        product.setStock(request.stock());

        return product;
    }

    private ProductResponse mapToResponse(Product product) {

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getStock()
        );
    }

    public ProductResponse createProduct(ProductRequest request) {

        Product product = mapToEntity(request);

        Product savedProduct = productRepository.save(product);

        return mapToResponse(savedProduct);
    }

    public ProductResponse getProductById(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                    new ProductNotFoundException(
                        "Product with ID " + id + " not found"
                    )
                );

        return mapToResponse(product);
    }

    public ProductResponse updateProduct(Long id, ProductRequest request) {

        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() ->
                    new ProductNotFoundException(
                        "Product with ID " + id + " not found"
                    )
                );

        existingProduct.setName(request.name());
        existingProduct.setDescription(request.description());
        existingProduct.setPrice(request.price());
        existingProduct.setStock(request.stock());

        Product updatedProduct = productRepository.save(existingProduct);

        return mapToResponse(updatedProduct);
    }

    public void deleteProduct(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                    new ProductNotFoundException(
                        "Product with ID " + id + " not found"
                    )
                );

        productRepository.delete(product);
    }


public Page<ProductResponse> getAllProducts(
        int page, int size, String sortBy, String direction) {

    if (page < 0) {
        throw new IllegalArgumentException("Page number cannot be negative");
    }

    if (size < 1 || size > 100) {
        throw new IllegalArgumentException("Page size must be between 1 and 100");
    }

    List<String> allowedFields = List.of("id", "name", "price", "stock");

    if (!allowedFields.contains(sortBy)) {
        throw new IllegalArgumentException("Invalid sorting field");
    }

    if (!direction.equalsIgnoreCase("asc")
            && !direction.equalsIgnoreCase("desc")) {
        throw new IllegalArgumentException("Invalid sorting direction");
    }

    Sort sort = direction.equalsIgnoreCase("desc")
            ? Sort.by(sortBy).descending()
            : Sort.by(sortBy).ascending();

    Pageable pageable = PageRequest.of(page, size, sort);

    Page<Product> productPage = productRepository.findAll(pageable);

    return productPage.map(this::mapToResponse);
}

public List<ProductResponse> searchProducts(String keyword){
	List<Product>products=productRepository
			.findByNameContainingIgnoreCase(keyword);
	
	return products.stream()
			.map(this::mapToResponse)
			.toList();
}
public List<ProductResponse> filterProductsByPrice(
        BigDecimal minPrice, BigDecimal maxPrice) {

    List<Product> products =
            productRepository.findByPriceBetween(minPrice, maxPrice);

    return products.stream()
            .map(this::mapToResponse)
            .toList();
}

}