package com.example.graduate_work.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(description = "Создание или обновление объявления")
public class CreateOrUpdateAdDto {
    @NotBlank
    @Size(min = 4, max = 32)
    @Schema(description = "Название", example = "Продам велосипед", requiredMode = Schema.RequiredMode.REQUIRED)
    private String title;

    @NotNull
    @Min(0)
    @Max(10_000_000)
    @Schema(description = "Цена", example = "15000", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer price;

    @NotBlank
    @Size(min = 8, max = 64)
    @Schema(description = "Описание", example = "Велосипед в хорошем состоянии", requiredMode = Schema.RequiredMode.REQUIRED)
    private String description;
}
