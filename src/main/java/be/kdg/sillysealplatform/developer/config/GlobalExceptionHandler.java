//// be/kdg/sillysealplatform/developer/config/GlobalExceptionHandler.java
//package be.kdg.sillysealplatform.developer.config;
//
//import be.kdg.sillysealplatform.developer.adapters.in.dto.response.ErrorResponseDto;
//import be.kdg.sillysealplatform.developer.domain.exception.DeveloperNotFoundException;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//import org.springframework.web.bind.annotation.RestControllerAdvice;
//import org.springframework.web.context.request.WebRequest;
//
//import java.time.Instant;
//
//@RestControllerAdvice
//public class GlobalExceptionHandler {
//
//    @ExceptionHandler(IllegalArgumentException.class)
//    public ResponseEntity<ErrorResponseDto> handleIllegalArgumentException(
//            IllegalArgumentException ex,
//            WebRequest request
//    ) {
//        return buildErrorResponse(ex.getMessage(), HttpStatus.BAD_REQUEST, request);
//    }
//
//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<ErrorResponseDto> handleGenericException(
//            Exception ex,
//            WebRequest request
//    ) {
//        return buildErrorResponse(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR, request);
//    }
//
//    private ResponseEntity<ErrorResponseDto> buildErrorResponse(
//            String message,
//            HttpStatus status,
//            WebRequest request
//    ) {
//        String path = request.getDescription(false).replace("uri=", "");
//
//        ErrorResponseDto body = new ErrorResponseDto(
//                Instant.now(),
//                status.value(),
//                status.name(),
//                message,
//                path
//        );
//
//        return new ResponseEntity<>(body, status);
//    }
//
//    @ExceptionHandler(DeveloperNotFoundException.class)
//    public ResponseEntity<ErrorResponseDto> handleDeveloperNotFound(
//            DeveloperNotFoundException ex,
//            WebRequest request
//    ) {
//        return buildErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND, request);
//    }
//}
