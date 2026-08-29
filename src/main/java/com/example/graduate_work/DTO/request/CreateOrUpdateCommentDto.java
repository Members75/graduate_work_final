package com.example.graduate_work.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(description = "Комментарий к объявлению")
public class CreateOrUpdateCommentDto {
    @NotBlank
    @Size(min = 8, max = 64)
    @Schema(description = "Текст комментария", example = "Хороший товар, всё соответствует описанию", requiredMode = Schema.RequiredMode.REQUIRED)
    private String text;
}
