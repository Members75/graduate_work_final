package com.example.graduate_work.DTO.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Объявление")
public class AdResponse {
    @Schema(description = "ID объявления", example = "123")
    private Long pk;
    @Schema(description = "Название", example = "Продам велосипед")
    private String title;
    @Schema(description = "Цена", example = "15000")
    private Integer price;
    @Schema(description = "Описание", example = "Велосипед в хорошем состоянии")
    private String description;
    @Schema(description = "ID автора", example = "42")
    private Long author;
    @Schema(description = "Путь к изображению", example = "/images/ad-123.jpg")
    private String image;
}
