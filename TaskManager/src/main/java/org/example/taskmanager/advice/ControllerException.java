/*package org.example.taskmanager.advice;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.HashMap;
import java.util.Map;


@ExceptionHandler(value = MethodArgumentNotValidException.class)
@RestControllerAdvice(HttpStatus.BAD_REQUEST)
public class ControllerException {

    public Map<String,String> getErrorValidation(MethodArgumentNotValidException ex){
        Map<String,String> error = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(
                err -> error.put(err.getField(),err.getDefaultMessage()));
        return error;
    }

}
*/