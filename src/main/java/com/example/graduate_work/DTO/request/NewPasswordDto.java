package com.example.graduate_work.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(description = "Обновление пароля")
public class NewPasswordDto {
    @NotBlank
    @Size(min = 8, max = 16)
    @Schema(description = "Текущий пароль", example = "oldSecret123", requiredMode = Schema.RequiredMode.REQUIRED)
    private String currentPassword;

    @NotBlank
    @Size(min = 8, max = 16)
    @Schema(description = "Новый пароль", example = "newSecret123", requiredMode = Schema.RequiredMode.REQUIRED)
    private String newPassword;
}
