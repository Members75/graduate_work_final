package com.example.graduate_work.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Locale;
import java.util.UUID;

@Component
public class FileStorageUtil {
    private final Path storageRoot;

    public FileStorageUtil(@Value("${file.storage.path:./uploads}") String storagePath) throws IOException {
        this.storageRoot = Paths.get(storagePath).toAbsolutePath().normalize();
        Files.createDirectories(storageRoot);
    }

    public String storeFile(MultipartFile file, String prefix) throws IOException {
        String extension = getExtension(file.getOriginalFilename());
        String fileName = prefix + "-" + UUID.randomUUID() + extension;
        Path target = resolveSafely(fileName);
        file.transferTo(target);
        return fileName;
    }

    public Resource getResource(String fileName) {
        try {
            Path target = resolveSafely(fileName);
            Resource resource = new UrlResource(target.toUri());
            if (!resource.exists() || !resource.isReadable()) {
                throw new IllegalArgumentException("Файл изображения не найден");
            }
            return resource;
        } catch (MalformedURLException exception) {
            throw new IllegalArgumentException("Файл изображения не найден", exception);
        }
    }

    public MediaType getContentType(String fileName) {
        try {
            String contentType = Files.probeContentType(resolveSafely(fileName));
            return contentType == null
                    ? MediaType.APPLICATION_OCTET_STREAM
                    : MediaType.parseMediaType(contentType);
        } catch (IOException | IllegalArgumentException exception) {
            return MediaType.APPLICATION_OCTET_STREAM;
        }
    }

    private Path resolveSafely(String fileName) {
        Path target = storageRoot.resolve(fileName).normalize();
        if (!target.startsWith(storageRoot)) {
            throw new IllegalArgumentException("Недопустимый путь к файлу");
        }
        return target;
    }

    private String getExtension(String fileName) {
        if (fileName == null) {
            return ".bin";
        }
        int index = fileName.lastIndexOf('.');
        return index > 0 ? fileName.substring(index).toLowerCase(Locale.ROOT) : ".bin";
    }
}
