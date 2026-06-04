package ra.demo.advice;

import org.springframework.beans.factory.support.ManagedProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ra.demo.exception.CategoryNotFoundException;
import ra.demo.model.dto.response.ApiDataResonse;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

@RestControllerAdvice
public class APIControllerAdvice {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiDataResonse<Map<String, String>>> handleMethodArgument(MethodArgumentNotValidException me) {
        Map<String, String> map = new HashMap<>();
        for (FieldError error : me.getFieldErrors()) {
            map.put(error.getField(), error.getDefaultMessage());
        }

        return new ResponseEntity<>(new ApiDataResonse<>(
                false,
                "Lỗi thêm mới danh mục",
                null,
                map,
                HttpStatus.BAD_REQUEST
        ), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(CategoryNotFoundException.class)
    public ResponseEntity<ApiDataResonse<String>> handNoSuchELement(CategoryNotFoundException ce) {
        return new ResponseEntity<>(new ApiDataResonse<>(
                false,
                "Danh mục không tồn tại",
                null,
                ce.getLocalizedMessage(),
                HttpStatus.NOT_FOUND
        ), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiDataResonse<String>> handleException(Exception ex) {
        return new ResponseEntity<>(new ApiDataResonse<>(
                false,
                "Có lỗi xảy ra!",
                null,
                ex.getLocalizedMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR
        ), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
