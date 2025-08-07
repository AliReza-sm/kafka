package ir.maktabsharif.kafka.controller;

import ir.maktabsharif.kafka.dto.UserDto;
import ir.maktabsharif.kafka.dto.UserResponseDto;
import ir.maktabsharif.kafka.entity.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ir.maktabsharif.kafka.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserResponseDto> createUser(@RequestBody UserDto request) {
        UserResponseDto savedUser = userService.createUser(request);
        return ResponseEntity.ok(savedUser);
    }
}