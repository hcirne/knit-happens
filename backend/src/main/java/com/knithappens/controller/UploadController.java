package com.knithappens.controller;

import com.knithappens.exception.ProjectNotFoundException;
import com.knithappens.storage.ImageType;
import com.knithappens.storage.PhotoStorage;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Serves the stored photos to the browser (used by the project cards and pages). */
@RestController
@RequestMapping("/api/uploads")
public class UploadController {

    // Only names that we generated ourselves: a random id and a known extension.
    private static final Pattern GENERATED_NAME =
            Pattern.compile("^[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}\\.(jpg|png|webp)$");

    private final PhotoStorage storage;

    public UploadController(PhotoStorage storage) {
        this.storage = storage;
    }

    @GetMapping("/{fileName}")
    public ResponseEntity<Resource> photo(@PathVariable("fileName") String fileName) {
        Matcher matcher = GENERATED_NAME.matcher(fileName);
        if (!matcher.matches()) {
            throw new ProjectNotFoundException("Photo not found.");
        }
        ImageType type = ImageType.fromExtension(matcher.group(1))
                .orElseThrow(() -> new ProjectNotFoundException("Photo not found."));
        Resource file = storage.load(fileName)
                .orElseThrow(() -> new ProjectNotFoundException("Photo not found."));
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(type.getContentType()))
                .body(file);
    }
}
