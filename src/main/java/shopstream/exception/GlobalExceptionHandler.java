package shopstream.exception;


import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
   @ExceptionHandler(ProductNotFoundException.class)
   public ResponseEntity<Map<String,Object>> handleProductNotFound(
		   ProductNotFoundException exception){
	   Map<String,Object> errorResponse=Map.of(
			   "status",404,
			   "error","Product not found",
			   "message",exception.getMessage());
	   
	   return ResponseEntity
			   .status(HttpStatus.NOT_FOUND)
			   .body(errorResponse);
			   
   }
   
   @ExceptionHandler(MethodArgumentNotValidException.class)
   public ResponseEntity<Map<String,Object>>handleValidationErrors(
		   MethodArgumentNotValidException exception){
	   
	   
	   List<String> errors=exception.getBindingResult()
			   .getFieldErrors()
			   .stream()
			   .map(error->error.getDefaultMessage())
			   .toList();
			   
	   Map<String,Object> errorResponse=Map.of(
			   "status",400,
			   "error","validation failed",
			   "message", errors);
	   
	   
	   
	   return ResponseEntity
			   .status(HttpStatus.BAD_REQUEST)
			   .body(errorResponse);
	   
   }
   @ExceptionHandler(IllegalArgumentException.class)
   public ResponseEntity<Map<String,Object>>handleArgument(IllegalArgumentException exception){
	   Map<String,Object> errorResponse=Map.of(
			   "status",400,
			   "error","Invalid Request",
			   "message",exception.getMessage());
	   
	   return ResponseEntity
			   .status(HttpStatus.BAD_REQUEST)
			   .body(errorResponse);
   }
   
}
