package edu.iuh.jobhunter.config;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.oauth2.server.resource.web.BearerTokenAuthenticationEntryPoint;
import org.springframework.security.oauth2.server.resource.web.access.BearerTokenAccessDeniedHandler;
import org.springframework.security.web.SecurityFilterChain;

import com.nimbusds.jose.jwk.source.ImmutableSecret;
import com.nimbusds.jose.util.Base64;

import edu.iuh.jobhunter.util.SecurityUtil;

// cấu hình security cho ứng dụng, bao gồm cấu hình password encoder và cấu hình bảo mật cho các endpoint
@Configuration
@EnableMethodSecurity(securedEnabled = true)
public class SecurityConfiguration {
    @Value("${king.jwt.base64-secret}")
    private String jwtKey;

    // cấu hình password encoder để mã hóa mật khẩu người dùng
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http,
            CustomAuthenticationEntryPoint customAuthenticationEntryPoint) throws Exception {
        http
                .csrf(c -> c.disable())
                .authorizeHttpRequests(
                        authz -> authz
                                .requestMatchers("/", "/auth/login").permitAll() // Cho phép truy cập vào endpoint "/" và "/auth/login" mà không cần xác thực
                                .anyRequest().authenticated())
                .oauth2ResourceServer(
                        oath2 -> oath2
                                .jwt(Customizer.withDefaults())// Tách Bear Token ra khỏi header Authorization và giải mã token để lấy thông tin người dùng
                                .authenticationEntryPoint(customAuthenticationEntryPoint))// Cấu hình để sử dụng CustomAuthenticationEntryPoint để xử lý lỗi khi người dùng không có quyền truy cập vào một endpoint nào đó
                // .exceptionHandling(
                //         exceptions -> exceptions
                //                 .authenticationEntryPoint(customAuthenticationEntryPoint) //401
                //                 .accessDeniedHandler(new BearerTokenAccessDeniedHandler()) //403
                // )
                .formLogin(f -> f.disable()) // tắt form login mặc định của Spring Security

                // Nói cho Spring Security không tạo session, vì chúng ta sẽ sử dụng JWT để xác thực người dùng
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        return http.build();
    }

    // cấu hình JwtEncoder và JwtDecoder để mã hóa và giải mã JWT token sử dụng secret key được cấu hình trong application.properties
    @Bean
    public JwtEncoder jwtEncoder() {
        return new NimbusJwtEncoder(new ImmutableSecret<>(getSecretKey()));
    }

    private SecretKey getSecretKey() {
        byte[] keyBytes = Base64.from(jwtKey).decode();
        return new SecretKeySpec(keyBytes, 0, keyBytes.length, SecurityUtil.JWT_ALGORITHM.getName());
    }

    // cấu hình JwtDecoder để giải mã JWT token và kiểm tra tính hợp lệ của token khi người dùng gửi yêu cầu đến các endpoint cần xác thực
    @Bean
    public JwtDecoder jwtDecoder() {
        NimbusJwtDecoder jwtDecoder = NimbusJwtDecoder.withSecretKey(
                getSecretKey()).macAlgorithm(SecurityUtil.JWT_ALGORITHM).build();

        return token -> {
            try {
                return jwtDecoder.decode(token);
            } catch (Exception e) {
                System.out.println(">>> JWT error: " + e.getMessage());
                throw e;
            }
        };
    }

    // convert data chứa trong token, lưu vào SecurityContext để sử dụng trong các controller
    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter() {
        JwtGrantedAuthoritiesConverter grantedAuthoritiesConverter = new JwtGrantedAuthoritiesConverter();
        grantedAuthoritiesConverter.setAuthorityPrefix("");
        grantedAuthoritiesConverter.setAuthoritiesClaimName("user");

        JwtAuthenticationConverter jwtAuthenticationConverter = new JwtAuthenticationConverter();
        jwtAuthenticationConverter.setJwtGrantedAuthoritiesConverter(grantedAuthoritiesConverter);

        return jwtAuthenticationConverter;
    }
}
