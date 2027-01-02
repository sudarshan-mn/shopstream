package shopstream.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import shopstream.dto.ProductRequest;
import shopstream.dto.ProductResponse;
import shopstream.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    // Constructor Injection
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // CREATE PRODUCT
    @PostMapping
    public ResponseEntity<ProductResponse>createProduct(
    		@Valid @RequestBody ProductRequest request){
    	ProductResponse response=productService.createProduct(request);
    	
    	return ResponseEntity
    			.status(HttpStatus.CREATED)
    			.body(response);
    }
    
    

    // GET ALL PRODUCTS
    @GetMapping
    public ResponseEntity<Page<ProductResponse>> getAllProducts(
    		@RequestParam(defaultValue ="0")int page,
    		@RequestParam(defaultValue ="10")int size,
    		 @RequestParam(defaultValue = "id") String sortBy,
    	        @RequestParam(defaultValue = "asc") String direction) {
        Page<ProductResponse> products=productService.getAllProducts(page,size,sortBy,direction);
        
        return ResponseEntity.ok(products);
    }

    // GET PRODUCT BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable Long id) {
        ProductResponse response= productService.getProductById(id);
    
    return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(
    		@PathVariable Long id,
    		@Valid@RequestBody ProductRequest request) {
    	ProductResponse updatedProduct= productService.updateProduct(id, request);
    	
    	return ResponseEntity.ok(updatedProduct);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id){
    	productService.deleteProduct(id);
    	
    	return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<ProductResponse>> searchProducts(
    		@RequestParam String keyword){
    	List<ProductResponse> products = productService.searchProducts(keyword);
    	
    	return ResponseEntity.ok(products);
    }

@GetMapping("/filter/price")
public ResponseEntity<List<ProductResponse>> filterProductsByPrice(
        @RequestParam BigDecimal minPrice,
        @RequestParam BigDecimal maxPrice) {

    List<ProductResponse> products =
            productService.filterProductsByPrice(minPrice, maxPrice);

    return ResponseEntity.ok(products);
}

}