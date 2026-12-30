package shopstream.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import shopstream.dto.HealthResponse;

@RestController
public class HealthController {
	
	@GetMapping("/api/health")
	public HealthResponse healthCheck() {
		return new HealthResponse(
				"ShopStream",
				"UP",
				"ShopStream backend is running");
	}

}
