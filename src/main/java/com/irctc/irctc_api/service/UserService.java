package com.irctc.irctc_api.service;

import com.irctc.irctc_api.dto.UserResponseDto;
import com.irctc.irctc_api.entity.User;
import com.irctc.irctc_api.exception.UserNotFoundException;
import com.irctc.irctc_api.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Page<User> getAllUsers(
            int page,
            int size,
            String sortBy) {

        return userRepository.findAll(
                PageRequest.of(
                        page,
                        size,
                        Sort.by(sortBy)
                )
        );
    }

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    public User getUserById(int id) {

        return userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found with id: " + id));
    }

    public void deleteUser(int id) {
        userRepository.deleteById(id);
    }

    public User updateUser(int id, User updatedUser) {

        User existingUser = userRepository
                .findById(id)
                .orElse(null);

        if (existingUser == null) {
            return null;
        }

        existingUser.setName(updatedUser.getName());
        existingUser.setEmail(updatedUser.getEmail());
        existingUser.setPassword(updatedUser.getPassword());
        existingUser.setRole(updatedUser.getRole());

        return userRepository.save(existingUser);
    }

    public UserResponseDto getUserDtoById(int id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found with id: " + id));

        return new UserResponseDto(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole()
        );
    }
}