package com.progresssoft.Bloomberg.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.progresssoft.Bloomberg.dto.ExceptionDTO;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {


    // 500 – Unexpected errors

    @ExceptionHandler({Throwable.class})
    public @ResponseBody ResponseEntity<ExceptionDTO> handleGeneralException(Throwable t) {

        log.error("Unexpected server error", t);

        ExceptionDTO dto = ExceptionDTO.builder()
                .error(ErrorCode.INTERNAL_ERROR.get())
                .message("Internal server error")
                .details(t.getMessage())
                .build();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(dto);
    }


 
    // 400 – Invalid Deal Format

    @ExceptionHandler({InvalidDealFormatException.class})
    public @ResponseBody ResponseEntity<ExceptionDTO> handleInvalidDeal(InvalidDealFormatException e) {

        log.error("Invalid deal input: {}", e.getMessage());

        ExceptionDTO dto = ExceptionDTO.builder()
                .error(ErrorCode.INVALID_DEAL_INPUT.get())
                .message(e.getMessage())
                .details("Validation failed")
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(dto);
    }


    // 409 – Duplicate Deal

    @ExceptionHandler({DealAlreadyExistsException.class})
    public @ResponseBody ResponseEntity<ExceptionDTO> handleDuplicateDeal(DealAlreadyExistsException e) {

        log.warn("Duplicate deal: {}", e.getMessage());

        ExceptionDTO dto = ExceptionDTO.builder()
                .error(ErrorCode.DUPLICATE_DEAL.get())
                .message(e.getMessage())
                .details("Deal ID already exists")
                .build();

        return ResponseEntity.status(HttpStatus.CONFLICT).body(dto);
    }


    // 400 – Path parameter invalid (/deal/abc)

    @ExceptionHandler({MethodArgumentTypeMismatchException.class})
    public @ResponseBody ResponseEntity<ExceptionDTO> handleInvalidPath(MethodArgumentTypeMismatchException e) {

        log.error("Invalid path parameter: {}", e.getMessage());

        ExceptionDTO dto = ExceptionDTO.builder()
                .error(ErrorCode.INVALID_PATH_PARAMETER.get())
                .message("Invalid path parameter")
                .details(e.getMessage())
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(dto);
    }


 
    // 400 – Spring @Valid errors (if used)

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public @ResponseBody ResponseEntity<ExceptionDTO> handleBeanValidation(MethodArgumentNotValidException e) {

        String msg = e.getBindingResult().getFieldError() != null ?
                e.getBindingResult().getFieldError().getDefaultMessage() :
                "Validation error";

        log.error("Bean validation error: {}", msg);

        ExceptionDTO dto = ExceptionDTO.builder()
                .error(ErrorCode.INVALID_DEAL_INPUT.get())
                .message(msg)
                .details("Bean validation")
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(dto);
    }
}
