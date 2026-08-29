package com.example.graduate_work.controller;

import com.example.graduate_work.DTO.request.UpdateUserDto;
import com.example.graduate_work.DTO.response.UserResponse;
import com.example.graduate_work.constant.ApiPath;
import com.example.graduate_work.service.ImageService;
import com.example.graduate_work.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping(ApiPath.PATH_USERS)
@Tag(name = "Пользователи")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final ImageService imageService;

    @Operation(summary = "Получение профиля")
    @ApiResponse(responseCode = "200", description = "OK", content = @Content(schema = @Schema(implementation = UserResponse.class)))
    @SecurityRequirement(name = "basicAuth")
    @GetMapping(ApiPath.PATH_USERS_ME)
    public ResponseEntity<UserResponse> getMe(Authentication authentication) {
        return ResponseEntity.ok(userService.getProfile(authentication.getName()));
    }

    @Operation(summary = "Обновление профиля")
    @ApiResponse(responseCode = "200", description = "OK", content = @Content(schema = @Schema(implementation = UserResponse.class)))
    @SecurityRequirement(name = "basicAuth")
    @PatchMapping(ApiPath.PATH_USERS_ME)
    public ResponseEntity<UserResponse> updateMe(Authentication authentication, @Valid @RequestBody UpdateUserDto dto) {
        return ResponseEntity.ok(userService.updateProfile(authentication.getName(), dto));
    }

    @Operation(summary = "Обновление аватара")
    @ApiResponse(responseCode = "200", description = "OK")
    @SecurityRequirement(name = "basicAuth")
    @PostMapping(value = ApiPath.PATH_USERS_IMAGE, consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Void> uploadAvatar(Authentication authentication, @RequestPart("image") MultipartFile image) throws IOException {
        imageService.uploadUserAvatar(authentication.getName(), image);
        return ResponseEntity.ok().build();
    }
}
