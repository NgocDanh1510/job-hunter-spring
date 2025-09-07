package edu.iuh.jobhunter.config;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.HandlerMapping;

import edu.iuh.jobhunter.domain.Permission;
import edu.iuh.jobhunter.domain.Role;
import edu.iuh.jobhunter.domain.User;
import edu.iuh.jobhunter.service.UserService;
import edu.iuh.jobhunter.util.SecurityUtil;
import edu.iuh.jobhunter.util.error.PermissionException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// @Transactional
public class PermissionInterceptor implements HandlerInterceptor {

    @Autowired
    UserService userService;

    @Override
    @Transactional
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler)
            throws Exception {

        String path = (String) request.getAttribute(HandlerMapping.BEST_MATCHING_PATTERN_ATTRIBUTE);
        String requestURI = request.getRequestURI();
        String httpMethod = request.getMethod();

        System.out.println(">>> RUN preHandle");
        System.out.println(">>> path= " + path);
        System.out.println(">>> httpMethod= " + httpMethod);
        System.out.println(">>> requestURI= " + requestURI);

        String email = SecurityUtil.getCurrentUserLogin().isPresent()
                ? SecurityUtil.getCurrentUserLogin().get()
                : "";

        if (email != null && !email.isEmpty()) {
            User user = this.userService.handleGetUserByUsername(email);
            if (user != null) {
                Role role = user.getRole();
                if (role != null) {
                    List<Permission> permissions = role.getPermissions();
                    boolean isAllow = permissions.stream()
                            .anyMatch(permission -> permission.getApiPath().equalsIgnoreCase(path)
                                    && permission.getMethod().equalsIgnoreCase(httpMethod));
                    if (!isAllow) {
                        throw new PermissionException("Bạn không có quyền truy cập vào endpoint này");
                    }
                } else {
                    throw new PermissionException("Role của user không tồn tại");
                }
            }
        }
        return true;
    }
}