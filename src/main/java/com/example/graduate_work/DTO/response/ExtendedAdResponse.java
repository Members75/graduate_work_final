package com.example.graduate_work.DTO.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Расширенная информация об объявлении")
public class ExtendedAdResponse {
    @Schema(description = "ID объявления", example = "101") private Long pk;
    @Schema(description = "Имя автора", example = "Иван") private String authorFirstName;
    @Schema(description = "Фамилия автора", example = "Иванов") private String authorLastName;
    @Schema(description = "Описание", example = "Велосипед в отличном состоянии") private String description;
    @Schema(description = "Логин автора", example = "user@example.com") private String email;
    @Schema(description = "Изображение", example = "/images/ad-101.jpg") private String image;
    @Schema(description = "Телефон", example = "+79991234567") private String phone;
    @Schema(description = "Цена", example = "15000") private Integer price;
    @Schema(description = "Название", example = "Продам велосипед") private String title;
}
