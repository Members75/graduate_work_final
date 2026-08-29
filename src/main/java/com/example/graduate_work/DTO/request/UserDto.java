package com.example.graduate_work.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Результат регистрации")
public class UserDto {
    @Schema(description = "ID пользователя", example = "42")
    private Long id;

    @Schema(description = "Логин", example = "user123")
    private String login;

    @Schema(description = "Роль", example = "USER")
    private String role;
}
