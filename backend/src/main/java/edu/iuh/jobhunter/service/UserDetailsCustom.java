package edu.iuh.jobhunter.service;

import java.util.Collections;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import edu.iuh.jobhunter.domain.User;

// lớp này là một implementation của UserDetailsService, được sử dụng để tải thông tin người dùng từ cơ sở dữ liệu khi người dùng đăng nhập vào hệ thống. 
// Nó sử dụng UserService để truy xuất thông tin người dùng dựa trên tên người dùng (username) và trả về một đối tượng UserDetails chứa thông tin về người dùng đó, 
// bao gồm tên người dùng, mật khẩu và các quyền của người dùng. Nếu không tìm thấy người dùng nào với tên người dùng đã cho, nó sẽ ném ra một UsernameNotFoundException.
@Component("userDetailsService") // Đánh dấu lớp này là một bean của Spring và đặt tên cho bean là "userDetailsService"
public class UserDetailsCustom implements UserDetailsService {
    private final UserService userService;

    public UserDetailsCustom(UserService userService) {
        this.userService = userService;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = this.userService.handleGetUserByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("Username/password không hợp lệ");
        }
        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER")));
    }

}
