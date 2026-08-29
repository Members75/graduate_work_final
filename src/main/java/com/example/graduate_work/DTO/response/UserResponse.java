package com.example.graduate_work.DTO.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Профиль пользователя")
public class UserResponse {
    @Schema(description = "ID", example = "42") private Long id;
    @Schema(description = "Логин", example = "user123") private String login;
    @Schema(description = "Имя", example = "Иван") private String firstName;
    @Schema(description = "Фамилия", example = "Иванов") private String lastName;
    @Schema(description = "Телефон", example = "+79991234567") private String phone;
    @Schema(description = "Роль", example = "USER") private String role;
    @Schema(description = "Аватар", example = "/images/avatar-42.jpg") private String image;
}
