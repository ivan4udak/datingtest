package com.datingamazing.profile.api;

import com.datingamazing.profile.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<CreateUserResponse> create(@Valid @RequestBody CreateUserRequest req) {
        UUID id = userService.createOrGet(req.telegramId(), req.username());
        return ResponseEntity.ok(new CreateUserResponse(id, req.telegramId(), req.username()));
    }
}