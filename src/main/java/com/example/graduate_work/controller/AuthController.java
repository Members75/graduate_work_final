package com.example.graduate_work.controller;

import com.example.graduate_work.DTO.request.LoginDto;
import com.example.graduate_work.DTO.request.NewPasswordDto;
import com.example.graduate_work.DTO.request.RegisterDto;
import com.example.graduate_work.DTO.request.UserDto;
import com.example.graduate_work.constant.ApiPath;
import com.example.graduate_work.service.AuthService;
import com.example.graduate_work.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
@Tag(name = "Авторизация")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    private final UserService userService;

    @Operation(summary = "Регистрация пользователя", operationId = "register")
    @ApiResponse(responseCode = "201", description = "Created", content = @Content(schema = @Schema(implementation = UserDto.class)))
    @ApiResponse(responseCode = "400", description = "Bad Request")
    @PostMapping(ApiPath.PATH_REGISTER)
    public ResponseEntity<UserDto> register(@Valid @RequestBody RegisterDto dto) {
        return ResponseEntity.status(201).body(userService.register(dto));
    }

    @Operation(summary = "Авторизация пользователя", operationId = "login")
    @ApiResponse(responseCode = "200", description = "OK")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @PostMapping(ApiPath.PATH_LOGIN)
    public ResponseEntity<Void> login(@Valid @RequestBody LoginDto dto) {
        authService.login(dto);
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Смена пароля", operationId = "setPassword")
    @ApiResponse(responseCode = "200", description = "OK")
    @ApiResponse(responseCode = "400", description = "Bad Request")
    @SecurityRequirement(name = "basicAuth")
    @PostMapping(ApiPath.PATH_USERS_SET_PASSWORD)
    public ResponseEntity<Void> changePassword(Authentication authentication, @Valid @RequestBody NewPasswordDto dto) {
        userService.changePassword(authentication.getName(), dto);
        return ResponseEntity.ok().build();
    }
}
