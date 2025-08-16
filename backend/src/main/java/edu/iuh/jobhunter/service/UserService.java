package edu.iuh.jobhunter.service;

import java.util.List;

import org.springframework.stereotype.Service;

import edu.iuh.jobhunter.domain.User;
import edu.iuh.jobhunter.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // create new user
    public User handleCreateUser(User user) {
        return this.userRepository.save(user);
    }

    // get all users
    public List<User> handleGetAllUsers() {
        return this.userRepository.findAll();
    }

    // get user by id
    public User handleGetUserById(long id) {
        return this.userRepository.findById(id).orElse(null);
    }

    // update user
    public User handleUpdateUser(User user) {
        User currentUser = this.userRepository.findById(user.getId()).orElse(null);
        if (currentUser != null) {
            currentUser.setName(user.getName());
            currentUser.setEmail(user.getEmail());
            currentUser.setPassword(user.getPassword());
            return this.userRepository.save(currentUser);
        }
        return currentUser;
    }

    // delete user by id
    public void handleDeleteUser(long id) {
        this.userRepository.deleteById(id);
    }

    // get user by username (email)
    public User handleGetUserByUsername(String username) {
        return this.userRepository.findByEmail(username);
    }
}
