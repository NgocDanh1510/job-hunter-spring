package edu.iuh.jobhunter.service.error;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// Class này sẽ xử lý tất cả các exception của controller, nếu có exception nào được throw ra thì sẽ được xử lý ở đây
// Phạm vị global, tất cả các controller đều có thể sử dụng được
@RestControllerAdvice
public class GlobalException extends Exception {
    @ExceptionHandler(value = IdInvalidException.class)
    public ResponseEntity<String> handleIdInvalidException(IdInvalidException idInvalidException) {
        return new ResponseEntity<>(idInvalidException.getMessage(), HttpStatus.BAD_REQUEST);
    }
}
