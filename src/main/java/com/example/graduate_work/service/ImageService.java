package com.example.graduate_work.service;

import com.example.graduate_work.exception.ResourceNotFoundException;
import com.example.graduate_work.model.Ad;
import com.example.graduate_work.model.User;
import com.example.graduate_work.repository.AdRepository;
import com.example.graduate_work.repository.UserRepository;
import com.example.graduate_work.util.FileStorageUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class ImageService {
    private static final String IMAGE_URL_PREFIX = "/images/";
    private static final String AD_FILE_PREFIX = "ad";
    private static final String AVATAR_FILE_PREFIX = "avatar";

    private final AdRepository adRepository;
    private final UserRepository userRepository;
    private final FileStorageUtil fileStorageUtil;

    public String uploadAdImage(Long adId, MultipartFile file) throws IOException {
        Ad ad = adRepository.findById(adId)
                .orElseThrow(() -> new ResourceNotFoundException("Объявление не найдено"));
        validateImage(file);
        String fileName = fileStorageUtil.storeFile(file, AD_FILE_PREFIX + "-" + adId);
        ad.setImagePath(IMAGE_URL_PREFIX + fileName);
        adRepository.save(ad);
        return ad.getImagePath();
    }

    public String uploadUserAvatar(String login, MultipartFile file) throws IOException {
        User user = userRepository.findByLogin(login)
                .orElseThrow(() -> new ResourceNotFoundException("Пользователь не найден"));
        validateImage(file);
        String fileName = fileStorageUtil.storeFile(file, AVATAR_FILE_PREFIX + "-" + user.getId());
        user.setAvatarPath(IMAGE_URL_PREFIX + fileName);
        userRepository.save(user);
        return user.getAvatarPath();
    }

    public Resource getImage(String fileName) {
        try {
            return fileStorageUtil.getResource(fileName);
        } catch (IllegalArgumentException exception) {
            throw new ResourceNotFoundException("Изображение не найдено");
        }
    }

    public MediaType getContentType(String fileName) {
        return fileStorageUtil.getContentType(fileName);
    }

    private void validateImage(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Файл изображения не передан");
        }
        String contentType = file.getContentType();
        if (contentType == null || !contentType.toLowerCase(Locale.ROOT).startsWith("image/")) {
            throw new IllegalArgumentException("Разрешены только изображения");
        }
    }
}
