package com.example.graduate_work.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(description = "Обновление данных пользователя")
public class UpdateUserDto {
    @Size(min = 2, max = 16)
    @Schema(description = "Имя", example = "Иван")
    private String firstName;

    @Size(min = 2, max = 16)
    @Schema(description = "Фамилия", example = "Иванов")
    private String lastName;

    @Pattern(regexp = "\\+7\\s?\\(?\\d{3}\\)?\\s?\\d{3}-?\\d{2}-?\\d{2}")
    @Schema(description = "Телефон", example = "+79991234567")
    private String phone;
}
