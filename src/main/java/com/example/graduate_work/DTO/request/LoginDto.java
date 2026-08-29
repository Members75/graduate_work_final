package com.example.graduate_work.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(description = "Данные для входа пользователя")
public class LoginDto {
    @NotBlank
    @Size(min = 4, max = 32)
    @Schema(description = "Логин", example = "user123", requiredMode = Schema.RequiredMode.REQUIRED)
    private String username;

    @NotBlank
    @Size(min = 8, max = 16)
    @Schema(description = "Пароль", example = "secret123", requiredMode = Schema.RequiredMode.REQUIRED)
    private String password;
}
