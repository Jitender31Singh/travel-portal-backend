package com.travelPortal.exceptions;


import com.travelPortal.dtos.ApiResponse;
import org.springframework.http.*;

import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(
            ResourceNotFoundException.class
    )
    public ResponseEntity<?> handleNotFound(

            ResourceNotFoundException ex){

        return ResponseEntity

                .status(
                        HttpStatus.NOT_FOUND
                )

                .body(

                        ApiResponse.builder()

                                .success(false)

                                .message(
                                        ex.getMessage()
                                )

                                .build()
                );
    }

    @ExceptionHandler(
            BadRequestException.class
    )
    public ResponseEntity<?> handleBadRequest(

            BadRequestException ex){

        return ResponseEntity

                .badRequest()

                .body(

                        ApiResponse.builder()

                                .success(false)

                                .message(
                                        ex.getMessage()
                                )

                                .build()
                );
    }

    @ExceptionHandler(
            Exception.class
    )
    public ResponseEntity<?> generic(

            Exception ex){

        return ResponseEntity

                .status(
                        HttpStatus.INTERNAL_SERVER_ERROR
                )

                .body(

                        ApiResponse.builder()

                                .success(false)

                                .message(
                                        ex.getMessage()
                                )

                                .build()
                );
    }
}


