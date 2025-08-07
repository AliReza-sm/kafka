package ir.maktabsharif.kafka.service;

import ir.maktabsharif.kafka.dto.UserDto;
import ir.maktabsharif.kafka.dto.UserResponseDto;
import ir.maktabsharif.kafka.entity.User;
import org.springframework.stereotype.Service;
import ir.maktabsharif.kafka.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponseDto createUser(UserDto request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        User savedUser = userRepository.save(user);
        UserResponseDto responseDto = new UserResponseDto();
        responseDto.setId(savedUser.getId());
        responseDto.setUsername(savedUser.getUsername());
        responseDto.setEmail(savedUser.getEmail());
        return responseDto;
    }
}