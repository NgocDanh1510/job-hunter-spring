package edu.iuh.jobhunter.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import edu.iuh.jobhunter.domain.dto.LoginDTO;
import edu.iuh.jobhunter.domain.dto.RestLoginDTO;
import edu.iuh.jobhunter.util.SecurityUtil;
import jakarta.validation.Valid;

@RestController
public class AuthController {
    private final AuthenticationManagerBuilder authenticationManagerBuilder;
    private final SecurityUtil securityUtil;

    public AuthController(AuthenticationManagerBuilder authenticationManagerBuilder, SecurityUtil securityUtil) {
        this.authenticationManagerBuilder = authenticationManagerBuilder;
        this.securityUtil = securityUtil;
    }

    @PostMapping("/auth/login")
    public ResponseEntity<RestLoginDTO> login(@Valid @RequestBody LoginDTO loginDTO) {

        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                loginDTO.getUsername(), loginDTO.getPassword()); // Tạo một đối tượng AuthenticationToken từ thông tin đăng nhập của người dùng

        // Xác thực người dùng -> cần viết hàm loadUserByUsername
        // Sử dụng để xác thực người dùng dựa trên thông tin đăng nhập đã cung cấp. 
        // Nếu xác thực thành công, nó sẽ trả về một đối tượng Authentication chứa thông tin về người dùng đã xác thực.
        // Sẽ tự động gọi hàm loadUserByUsername trong UserDetailsCustom để lấy thông tin người dùng từ database và so sánh với thông tin đăng nhập của người dùng
        Authentication authentication = authenticationManagerBuilder.getObject().authenticate(authenticationToken);

        // create token
        String accessToken = this.securityUtil.createToken(authentication);

        SecurityContextHolder.getContext().setAuthentication(authentication);

        RestLoginDTO restLoginDTO = new RestLoginDTO();
        restLoginDTO.setAccessToken(accessToken);
        return ResponseEntity.ok().body(restLoginDTO);
    }
}
