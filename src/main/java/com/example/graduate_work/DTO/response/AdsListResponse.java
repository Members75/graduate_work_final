package com.example.graduate_work.DTO.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.util.Collections;
import java.util.List;

@Data
@Schema(description = "Список объявлений")
public class AdsListResponse {
    @Schema(description = "Количество объявлений", example = "5") private Integer count = 0;
    @Schema(description = "Объявления") private List<AdResponse> results = Collections.emptyList();
}
