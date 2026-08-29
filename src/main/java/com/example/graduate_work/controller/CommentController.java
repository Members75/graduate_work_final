package com.example.graduate_work.controller;

import com.example.graduate_work.DTO.request.CreateOrUpdateCommentDto;
import com.example.graduate_work.DTO.response.CommentResponse;
import com.example.graduate_work.DTO.response.CommentsListResponse;
import com.example.graduate_work.constant.ApiPath;
import com.example.graduate_work.service.CommentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(ApiPath.PATH_ADS)
@Tag(name = "Комментарии")
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;

    @Operation(summary = "Добавление комментария")
    @ApiResponse(responseCode = "201", description = "Created", content = @Content(schema = @Schema(type = "integer", format = "int64")))
    @SecurityRequirement(name = "basicAuth")
    @PostMapping(ApiPath.PATH_ADS_COMMENTS)
    public ResponseEntity<Long> addComment(@PathVariable Long adId, @Valid @RequestBody CreateOrUpdateCommentDto dto) {
        return ResponseEntity.status(201).body(commentService.addComment(adId, dto).getPk());
    }

    @Operation(summary = "Получение комментариев")
    @ApiResponse(responseCode = "200", description = "OK", content = @Content(schema = @Schema(implementation = CommentsListResponse.class)))
    @GetMapping(ApiPath.PATH_ADS_COMMENTS)
    public ResponseEntity<CommentsListResponse> getComments(@PathVariable Long adId) {
        return ResponseEntity.ok(commentService.getComments(adId));
    }

    @Operation(summary = "Удаление комментария")
    @ApiResponse(responseCode = "204", description = "No Content")
    @SecurityRequirement(name = "basicAuth")
    @DeleteMapping(ApiPath.PATH_ADS_COMMENT_BY_IDS)
    public ResponseEntity<Void> deleteComment(@PathVariable Long adId, @PathVariable Long commentId) {
        commentService.deleteComment(adId, commentId);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Обновление комментария")
    @ApiResponse(responseCode = "200", description = "OK", content = @Content(schema = @Schema(implementation = CommentResponse.class)))
    @SecurityRequirement(name = "basicAuth")
    @PutMapping(ApiPath.PATH_ADS_COMMENT_BY_IDS)
    public ResponseEntity<CommentResponse> updateComment(@PathVariable Long adId, @PathVariable Long commentId,
                                                         @Valid @RequestBody CreateOrUpdateCommentDto dto) {
        return ResponseEntity.ok(commentService.updateComment(adId, commentId, dto));
    }
}
