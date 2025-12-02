package customerservice.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {


//    @ExceptionHandler(ResourceNotFoundException.class)
//    public ResponseEntity<ErrorResponse> handleResourceNotFound(ResourceNotFoundException ex) {
//
//
//
//
//    }


//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity<?> handleValidationErrors(MethodArgumentNotValidException ex) {
//        String errors = ex.getBindingResult().getFieldErrors().stream()
//                .map(e -> e.getField() + " : " + e.getDefaultMessage())
//                .collect(Collectors.joining(", "));
//
//
//        return ResponseEntity.badRequest().body(
//                ErrorResponse.builder()
//                        .timestamp(LocalDateTime.now())
//                        .status(400)
//                        .message(errors)
//                        .build()
//        );
//    }
}