package com.javaweb.controlleradvice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.javaweb.CustomExceptions.FieldRequireException;
import com.javaweb.model.ErrorResponesDTO;;

@ControllerAdvice 
public class ControllerAdvisor extends ResponseEntityExceptionHandler {
    @ExceptionHandler(ArithmeticException.class)
    public ResponseEntity<Object> handleArithmeticException(ArithmeticException ex, WebRequest request) {
        Map<String, String> detailMap = new HashMap<>();
        detailMap.put("rule", "Số thực không thể chia cho số 0");
        detailMap.put("remake", "Hãy thay số 0 bằng số khác");

        List<Map<String, String>> details = new ArrayList<>();
        details.add(detailMap);
        
        ErrorResponesDTO errorResponesDTO = new ErrorResponesDTO();

        errorResponesDTO.setError(ex.getMessage());
        errorResponesDTO.setDetails(details);

        return new ResponseEntity<>(errorResponesDTO, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(FieldRequireException.class)
    public ResponseEntity<Object> handleFieldRequireException(FieldRequireException ex, WebRequest request) {
        Map<String, String> detailMap = new HashMap<>();
        detailMap.put("result", "Kết quả trả về có giá trị null");
        detailMap.put("check", "Hãy kiểm tra lại vì đang null đó!");

        List<Map<String, String>> details = new ArrayList<>();
        details.add(detailMap);
        
        ErrorResponesDTO errorResponesDTO = new ErrorResponesDTO();

        errorResponesDTO.setError(ex.getMessage());
        errorResponesDTO.setDetails(details);

        return new ResponseEntity<>(errorResponesDTO, HttpStatus.BAD_GATEWAY);
    }
}
