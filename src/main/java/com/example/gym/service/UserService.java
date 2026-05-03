package com.example.gym.service;

import com.example.gym.dto.UserDTO;
import com.example.gym.entity.User;
import com.example.gym.exception.BadRequestException;
import com.example.gym.exception.NotFoundException;
import com.example.gym.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserDTO createUser(UserDTO dto) {
        validateUser(dto);

        User user = new User();
        user.setFirstName(dto.firstName);
        user.setLastName(dto.lastName);
        user.setEmail(dto.email);

        return toDTO(userRepository.save(user));
    }

    public List<UserDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public UserDTO getUser(Long id) {
        return toDTO(
                userRepository.findById(id)
                        .orElseThrow(() -> new NotFoundException("Användare hittades inte"))
        );
    }

    public UserDTO updateUser(Long id, UserDTO dto) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Användare hittades inte"));

        validateUser(dto);

        user.setFirstName(dto.firstName);
        user.setLastName(dto.lastName);
        user.setEmail(dto.email);

        return toDTO(userRepository.save(user));
    }

    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new NotFoundException("Användare hittades inte");
        }
        userRepository.deleteById(id);
    }

    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Användare hittades inte"));
    }

    public UserDTO toDTO(User u) {
        return new UserDTO(u.getId(), u.getFirstName(), u.getLastName(), u.getEmail());
    }

    private void validateUser(UserDTO dto) {
        if (dto.firstName == null || dto.firstName.isBlank()) {
            throw new BadRequestException("Förnamn får inte vara tomt");
        }
        if (dto.lastName == null || dto.lastName.isBlank()) {
            throw new BadRequestException("Efternamn får inte vara tomt");
        }
        if (dto.email == null || dto.email.isBlank()) {
            throw new BadRequestException("Email får inte vara tomt");
        }
        if (!dto.email.contains("@")) {
            throw new BadRequestException("Email måste vara en giltig adress");
        }
    }
}
