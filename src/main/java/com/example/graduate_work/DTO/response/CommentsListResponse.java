package com.example.graduate_work.DTO.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.util.Collections;
import java.util.List;

@Data
@Schema(description = "Список комментариев")
public class CommentsListResponse {
    @Schema(description = "Количество комментариев", example = "3") private Integer count = 0;
    @Schema(description = "Комментарии") private List<CommentResponse> results = Collections.emptyList();
}
