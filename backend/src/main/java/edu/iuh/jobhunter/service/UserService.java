package edu.iuh.jobhunter.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import edu.iuh.jobhunter.domain.Company;
import edu.iuh.jobhunter.domain.Role;
import edu.iuh.jobhunter.domain.User;
import edu.iuh.jobhunter.domain.response.ResCreateUserDTO;
import edu.iuh.jobhunter.domain.response.ResUpdateUserDTO;
import edu.iuh.jobhunter.domain.response.ResUserDTO;
import edu.iuh.jobhunter.domain.response.ResultPaginationDTO;
import edu.iuh.jobhunter.repository.UserRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final CompanyService companyService;
    private final RoleService roleService;

    public UserService(UserRepository userRepository, CompanyService companyService, RoleService roleService) {
        this.userRepository = userRepository;
        this.companyService = companyService;
        this.roleService = roleService;
    }

    public User handleCreateUser(User user) {
        if (user.getCompany() != null) {
            Optional<Company> companyOptional = this.companyService.findById(user.getCompany().getId());
            user.setCompany(companyOptional.orElse(null));
        }
        if (user.getRole() != null) {
            Role role = this.roleService.fetchById(user.getRole().getId());
            user.setRole(role != null ? role : null);
        }
        return this.userRepository.save(user);
    }

    public void handleDeleteUser(long id) {
        this.userRepository.deleteById(id);
    }

    public User fetchUserById(long id) {
        return this.userRepository.findById(id).orElse(null);
    }

    public ResultPaginationDTO fetchAllUsers(Specification<User> spec, Pageable pageable) {
        Page<User> userPage = this.userRepository.findAll(spec, pageable);
        ResultPaginationDTO rs = new ResultPaginationDTO();
        ResultPaginationDTO.Meta mt = new ResultPaginationDTO.Meta();
        mt.setPage(pageable.getPageNumber() + 1);
        mt.setPageSize(pageable.getPageSize());

        mt.setPages(userPage.getTotalPages());
        mt.setTotal(userPage.getTotalElements());

        rs.setMeta(mt);

        List<ResUserDTO> listUser = userPage.getContent().stream().map(item->this.convertToResUserDTO(item)).collect(Collectors.toList());

        rs.setResult(listUser);
        return rs;
    }

    public User handleUpdateUser(User user) {
        User currentUser = this.fetchUserById(user.getId());
        if (currentUser != null) {
            currentUser.setAddress(user.getAddress());
            currentUser.setGender(user.getGender());
            currentUser.setAge(user.getAge());
            currentUser.setName(user.getName());
            if (user.getCompany() != null) {
                Optional<Company> companyOptional = this.companyService.findById(user.getCompany().getId());
                currentUser.setCompany(companyOptional.orElse(null));
            }
            if (user.getRole() != null) {
                Role role=this.roleService.fetchById(user.getRole().getId());
                currentUser.setRole(role!=null ? role : null);
            }
            currentUser = this.userRepository.save(currentUser);
        }
        return currentUser;
    }

    public User handleGetUserByUsername(String username) {
        return this.userRepository.findByEmail(username);
    }

    public boolean isEmailExists(String email) {
        return this.userRepository.existsByEmail(email);
    }

    public ResCreateUserDTO convertToResCreateUserDTO(User user) {
        ResCreateUserDTO rs = new ResCreateUserDTO();
        ResCreateUserDTO.CompanyUser companyUser = new ResCreateUserDTO.CompanyUser();

        rs.setId(user.getId());
        rs.setEmail(user.getEmail());
        rs.setName(user.getName());
        rs.setAge(user.getAge());
        rs.setCreatedAt(user.getCreatedAt());
        rs.setGender(user.getGender());
        rs.setAddress(user.getAddress());

        if (user.getCompany() != null) {
            companyUser.setId(user.getCompany().getId());
            companyUser.setName(user.getCompany().getName());
            rs.setCompany(companyUser);
        }
        return rs;
    }

    public ResUserDTO convertToResUserDTO(User user) {
        ResUserDTO rs = new ResUserDTO();
        ResUserDTO.CompanyUser com = new ResUserDTO.CompanyUser();
        ResUserDTO.RoleUser roleUser = new ResUserDTO.RoleUser();
        if (user.getCompany() != null) {
            com.setId(user.getCompany().getId());
            com.setName(user.getCompany().getName());
            rs.setCompany(com);
        }
        if (user.getRole() != null) {
            roleUser.setId(user.getRole().getId());
            roleUser.setName(user.getRole().getName());
            rs.setRole(roleUser);
        }
        rs.setId(user.getId());
        rs.setEmail(user.getEmail());
        rs.setName(user.getName());
        rs.setAge(user.getAge());
        rs.setCreatedAt(user.getCreatedAt());
        rs.setUpdateAt(user.getUpdatedAt());
        rs.setGender(user.getGender());
        rs.setAddress(user.getAddress());
        return rs;
    }

    public ResUpdateUserDTO convertToResUpdateUserDTO(User user) {
        ResUpdateUserDTO rs = new ResUpdateUserDTO();
        ResUpdateUserDTO.CompanyUser com = new ResUpdateUserDTO.CompanyUser();
        if (user.getCompany() != null) {
            com.setId(user.getCompany().getId());
            com.setName(user.getCompany().getName());
            rs.setCompany(com);
        }
        rs.setId(user.getId());
        rs.setName(user.getName());
        rs.setAge(user.getAge());
        rs.setUpdateAt(user.getUpdatedAt());
        rs.setGender(user.getGender());
        rs.setAddress(user.getAddress());
        return rs;
    }

    public void updateUserToken(String token, String email) {
        User currentUser = this.handleGetUserByUsername(email);
        if (currentUser != null) {
            currentUser.setRefreshToken(token);
            this.userRepository.save(currentUser);
        }
    }

    public User getUserByRefreshTokenAndEmail(String token, String email) {
        return this.userRepository.findByRefreshTokenAndEmail(token, email);
    }
}
