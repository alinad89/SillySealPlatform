// be/kdg/sillysealplatform/developer/config/GlobalExceptionHandler.java
package be.kdg.sillysealplatform.developer.config;

import be.kdg.sillysealplatform.developer.adapters.in.dto.response.ErrorResponseDto;
import be.kdg.sillysealplatform.developer.domain.exception.DeveloperNotFoundException;
import be.kdg.sillysealplatform.developer.domain.exception.GameAccessNotAllowedException;
import be.kdg.sillysealplatform.developer.domain.exception.GameNotFoundException;
import be.kdg.sillysealplatform.developer.domain.exception.GameRemovalNotAllowedException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.Instant;

import static be.kdg.sillysealplatform.developer.domain.exception.GameRemovalNotAllowedException.Reason.*;

//@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({IllegalArgumentException.class, IllegalStateException.class})
    public ResponseEntity<ErrorResponseDto> handleIllegalExceptions(
            RuntimeException ex,
            WebRequest request
    ) {
        return buildErrorResponse(ex.getMessage(), HttpStatus.BAD_REQUEST, request);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleGenericException(
            Exception ex,
            WebRequest request
    ) {
        return buildErrorResponse(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR, request);
    }

    private ResponseEntity<ErrorResponseDto> buildErrorResponse(
            String message,
            HttpStatus status,
            WebRequest request
    ) {
        String path = request.getDescription(false).replace("uri=", "");

        ErrorResponseDto body = new ErrorResponseDto(
                Instant.now(),
                status.value(),
                status.name(),
                message,
                path
        );

        return new ResponseEntity<>(body, status);
    }

    @ExceptionHandler(DeveloperNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleDeveloperNotFound(
            DeveloperNotFoundException ex,
            WebRequest request
    ) {
        return buildErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND, request);
    }

    @ExceptionHandler(GameNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleGameNotFound(
            GameNotFoundException ex,
            WebRequest request
    ) {
        return buildErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND, request);
    }
    @ExceptionHandler(GameRemovalNotAllowedException.class)
    public ResponseEntity<ErrorResponseDto> handleGameRemovalNotAllowed(
            GameRemovalNotAllowedException ex,
            WebRequest request
    ) {
        HttpStatus status = switch (ex.getReason()) {
            case NOT_ADMIN, WRONG_DEVELOPER -> HttpStatus.FORBIDDEN; // 403
            case INVALID_STATUS -> HttpStatus.CONFLICT;              // 409
        };

        return buildErrorResponse(ex.getMessage(), status, request);
    }

    @ExceptionHandler(GameAccessNotAllowedException.class)
    public ResponseEntity<ErrorResponseDto> handleAccessDenied(
            GameAccessNotAllowedException ex,
            WebRequest request
    ) {
        return buildErrorResponse(ex.getMessage(), HttpStatus.FORBIDDEN, request);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorResponseDto> handleSpringAccessDenied(
            AccessDeniedException ex,
            WebRequest request
    ) {
        return buildErrorResponse(ex.getMessage(), HttpStatus.FORBIDDEN, request);
    }


}
