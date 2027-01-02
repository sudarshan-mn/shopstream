package shopstream.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record ProductRequest(
		@NotBlank(message="Product name required")
		String name,
		
		@NotBlank(message="Product description is required")
		String description,
		
		
		@NotNull(message="Product price is required")
		@Positive(message="product price must be greater than zero")
		BigDecimal price,
		
		
		@NotNull(message="Stock quantity is required")
		@PositiveOrZero(message="Stock cannot be negetive")
		Integer stock) {

}
