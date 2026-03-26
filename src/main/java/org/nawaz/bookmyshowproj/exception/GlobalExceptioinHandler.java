package org.nawaz.bookmyshowproj.exception;

import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptioinHandler extends RuntimeException {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, Object>> handleRuntimeException(RuntimeException ex)
    {
        Map<String, Object> error = new HashMap<>();
        error.put("timeStamp", LocalDateTime.now());
        error.put("Message", ex.getMessage()); //it will catch the error on runtime and tell where error occured
        error.put("status", HttpStatus.BAD_REQUEST.value()); //it will catch the error on runtime and tell where error occured

        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleException(Exception ex)
    {
        Map<String, Object> error = new HashMap<>();
        error.put("timeStamp", LocalDateTime.now());
        error.put("Message", "Something went wrong" + ex.getMessage()); //it will catch the error on runtime and tell where error occured
        error.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value()); //it will catch the error on runtime and tell where error occured

        return ResponseEntity.badRequest().body(error);
    }
}
