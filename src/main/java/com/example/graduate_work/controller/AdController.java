package com.example.graduate_work.controller;

import com.example.graduate_work.DTO.request.CreateOrUpdateAdDto;
import com.example.graduate_work.DTO.response.AdResponse;
import com.example.graduate_work.DTO.response.AdsListResponse;
import com.example.graduate_work.DTO.response.ExtendedAdResponse;
import com.example.graduate_work.constant.ApiPath;
import com.example.graduate_work.service.AdService;
import com.example.graduate_work.service.ImageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping(ApiPath.PATH_ADS)
@Tag(name = "Объявления")
@RequiredArgsConstructor
public class AdController {
    private final AdService adService;
    private final ImageService imageService;

    @Operation(summary = "Создание объявления", operationId = "addAd")
    @ApiResponse(responseCode = "201", description = "Created", content = @Content(schema = @Schema(type = "integer", format = "int64")))
    @ApiResponse(responseCode = "400", description = "Bad Request")
    @SecurityRequirement(name = "basicAuth")
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Long> createAd(@RequestPart("data") @Valid CreateOrUpdateAdDto data,
                                         @RequestPart(value = "image", required = false) MultipartFile image) throws IOException {
        AdResponse response = adService.createAd(data);
        if (image != null && !image.isEmpty()) {
            imageService.uploadAdImage(response.getPk(), image);
        }
        return ResponseEntity.status(201).body(response.getPk());
    }

    @Operation(summary = "Получение всех объявлений", operationId = "getAds")
    @ApiResponse(responseCode = "200", description = "OK", content = @Content(schema = @Schema(implementation = AdsListResponse.class)))
    @GetMapping
    public ResponseEntity<AdsListResponse> getAllAds() { return ResponseEntity.ok(adService.getAllAds()); }

    @Operation(summary = "Получение объявлений пользователя", operationId = "getAdsMe")
    @ApiResponse(responseCode = "200", description = "OK", content = @Content(schema = @Schema(implementation = AdsListResponse.class)))
    @SecurityRequirement(name = "basicAuth")
    @GetMapping(ApiPath.PATH_ADS_ME)
    public ResponseEntity<AdsListResponse> getMyAds() { return ResponseEntity.ok(adService.getMyAds()); }

    @Operation(summary = "Получение объявления", operationId = "getAd")
    @ApiResponse(responseCode = "200", description = "OK", content = @Content(schema = @Schema(implementation = ExtendedAdResponse.class)))
    @ApiResponse(responseCode = "404", description = "Not Found")
    @GetMapping(ApiPath.PATH_ADS_ID)
    public ResponseEntity<ExtendedAdResponse> getAd(@PathVariable Long id) { return ResponseEntity.ok(adService.getAdById(id)); }

    @Operation(summary = "Обновление объявления", operationId = "updateAd")
    @ApiResponse(responseCode = "200", description = "OK", content = @Content(schema = @Schema(implementation = AdResponse.class)))
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @SecurityRequirement(name = "basicAuth")
    @PutMapping(ApiPath.PATH_ADS_ID)
    public ResponseEntity<AdResponse> updateAd(@PathVariable Long id, @Valid @RequestBody CreateOrUpdateAdDto dto) {
        return ResponseEntity.ok(adService.updateAd(id, dto));
    }

    @Operation(summary = "Удаление объявления", operationId = "removeAd")
    @ApiResponse(responseCode = "204", description = "No Content")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @SecurityRequirement(name = "basicAuth")
    @DeleteMapping(ApiPath.PATH_ADS_ID)
    public ResponseEntity<Void> deleteAd(@PathVariable Long id) {
        adService.deleteAd(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Обновление изображения объявления", operationId = "updateAdImage")
    @ApiResponse(responseCode = "200", description = "OK")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @SecurityRequirement(name = "basicAuth")
    @PostMapping(value = ApiPath.PATH_ADS_IMAGE, consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Void> uploadAdImage(@PathVariable Long id, @RequestPart("image") MultipartFile image) throws IOException {
        adService.checkOwnerOrAdmin(adService.findAdOrThrow(id).getAuthor());
        imageService.uploadAdImage(id, image);
        return ResponseEntity.ok().build();
    }
}
