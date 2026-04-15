package com.contentapp.service;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ContentService {

    private final String BASE_PATH = "uploads/";

    public Path saveVideo(MultipartFile file) throws IOException {

        // Generate unique folder
//        String folderId = UUID.randomUUID().toString();
    	String folderId = String.valueOf( (long) (Math.random() * 1_000_000_0000L));

        Path folderPath = Paths.get(BASE_PATH + folderId);
        Files.createDirectories(folderPath);

        // Save file
        Path filePath = folderPath.resolve(file.getOriginalFilename());

        // STREAMING WRITE (no memory issue)
        try (InputStream is = file.getInputStream()) {
            Files.copy(is, filePath, StandardCopyOption.REPLACE_EXISTING);
        }

        return filePath;
    }
}