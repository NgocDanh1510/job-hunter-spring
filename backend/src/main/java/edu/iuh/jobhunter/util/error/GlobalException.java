package edu.iuh.jobhunter.util.error;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import edu.iuh.jobhunter.domain.RestResponse;

// Class này sẽ xử lý tất cả các exception của controller, nếu có exception nào được throw ra thì sẽ được xử lý ở đây
// Phạm vị global, tất cả các controller đều có thể sử dụng được
@RestControllerAdvice
public class GlobalException extends Exception {

    // Xử lý id truyền lên không hợp lệ
    @ExceptionHandler(value = { IdInvalidException.class, UsernameNotFoundException.class,
            BadCredentialsException.class })
    public ResponseEntity<RestResponse<Object>> handleIdInvalidException(IdInvalidException idInvalidException) {
        RestResponse<Object> res = new RestResponse<Object>();
        res.setStatusCode(HttpStatus.BAD_REQUEST.value());
        res.setError(idInvalidException.getMessage());
        res.setMessage("Exception occurred");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
    }

    // Xử lý lỗi validate dữ liệu truyền lên khi login
    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    public ResponseEntity<RestResponse<Object>> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException e) {

        // Lấy thông tin lỗi từ exception
        BindingResult bindingResult = e.getBindingResult();
        final List<FieldError> fieldErrors = bindingResult.getFieldErrors();

        // Tạo response trả về cho client
        RestResponse<Object> res = new RestResponse<Object>();
        res.setStatusCode(HttpStatus.BAD_REQUEST.value());
        res.setError(e.getBody().getDetail());

        // Lấy tất cả các lỗi và trả về cho client, nếu có nhiều lỗi thì trả về một list, nếu chỉ có một lỗi thì trả về một string
        List<String> errorMessages = fieldErrors.stream().map(f -> f.getDefaultMessage()).toList();
        res.setMessage(errorMessages.size() > 1 ? errorMessages : errorMessages.get(0));

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
    }

}