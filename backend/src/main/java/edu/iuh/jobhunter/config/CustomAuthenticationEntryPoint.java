package edu.iuh.jobhunter.config;

import java.io.IOException;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.oauth2.server.resource.web.BearerTokenAuthenticationEntryPoint;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

import edu.iuh.jobhunter.domain.RestResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

// lớp này là một implementation của AuthenticationEntryPoint, được sử dụng để xử lý lỗi khi người dùng không có quyền truy cập vào một endpoint nào đó.
// Khi người dùng cố gắng truy cập vào một endpoint mà họ không có quyền truy cập, Spring Security sẽ gọi phương thức commence của lớp này để trả về một response lỗi cho client.
// Trong phương thức commence, nó sẽ trả về một response với mã lỗi 401 Unauthorized và một message giải thích lý do tại sao người dùng không có quyền truy cập vào endpoint đó.
@Component
// @RequiredArgsConstructor
public class CustomAuthenticationEntryPoint implements AuthenticationEntryPoint {
    private final AuthenticationEntryPoint delegate = new BearerTokenAuthenticationEntryPoint();

    private final ObjectMapper mapper;

    public CustomAuthenticationEntryPoint(ObjectMapper mapper) {
        this.mapper = mapper;
    }

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response,
            AuthenticationException authException) throws IOException, ServletException {
        this.delegate.commence(request, response, authException);
        response.setContentType("application/json;charset=UTF-8");

        RestResponse<Object> res = new RestResponse<Object>();
        res.setStatusCode(HttpStatus.UNAUTHORIZED.value());

        String errorMessage = Optional.ofNullable(authException.getCause())//null
                .map(Throwable::getMessage)
                .orElse(authException.getMessage());
        res.setError(errorMessage);
        
        res.setMessage(
                "Token không hợp lệ hoặc đã hết hạn. Vui lòng đăng nhập lại để lấy token mới.");

        mapper.writeValue(response.getWriter(), res);
    }
}