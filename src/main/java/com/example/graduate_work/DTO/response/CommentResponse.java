package com.example.graduate_work.DTO.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Комментарий")
public class CommentResponse {
    @Schema(description = "ID автора", example = "1") private Long author;
    @Schema(description = "Аватар автора", example = "/images/avatar-1.jpg") private String authorImage;
    @Schema(description = "Имя автора", example = "Иван") private String authorFirstName;
    @Schema(description = "Дата создания в миллисекундах", example = "1718901234000") private Long createdAt;
    @Schema(description = "ID комментария", example = "201") private Long pk;
    @Schema(description = "Текст", example = "Отличный товар!") private String text;
}
