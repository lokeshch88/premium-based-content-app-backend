package com.contentapp.controller;

import java.awt.PageAttributes.MediaType;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaTypeFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.contentapp.service.ContentService;

@RestController
@RequestMapping("/content")
public class ContentController {

    @Autowired
    private ContentService contentService;

    @PostMapping("/upload")
    public ResponseEntity<Path> uploadVideo(@RequestParam("file") MultipartFile file) throws IOException {

        Path folder = contentService.saveVideo(file);
        return ResponseEntity.ok(folder); // return folder ID
    }
    
    @PostMapping("/stream")
    public ResponseEntity<Resource> stream(@RequestBody Map<String, String> body) throws IOException {

        String path = body.get("path");

        Path filePath = Paths.get(path);
        Resource resource = new UrlResource(filePath.toUri());

        return ResponseEntity.ok()
                .header("Content-Type", "application/octet-stream") // ✅ no MediaType
                .body(resource);
    }
}