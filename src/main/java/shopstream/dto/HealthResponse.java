package shopstream.dto;

public record HealthResponse(
		String application,
		String status,
		String messange) {

}
//http message converter working with jackson convetts the object into json