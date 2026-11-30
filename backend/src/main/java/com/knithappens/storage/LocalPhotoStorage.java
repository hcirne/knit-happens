package com.knithappens.storage;

import com.knithappens.exception.InvalidPhotoException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

/** Keeps the photos in a folder on this computer (setting: knit.upload-dir). */
@Component
public class LocalPhotoStorage implements PhotoStorage {

    private final Path root;

    public LocalPhotoStorage(@Value("${knit.upload-dir}") String uploadDir) {
        this.root = Path.of(uploadDir).toAbsolutePath().normalize();
    }

    @Override
    public String save(byte[] content, ImageType type) {
        // A random name: nobody can guess it, and the user's own file name is never used.
        String fileName = UUID.randomUUID() + "." + type.getExtension();
        try {
            Files.createDirectories(root);
            Files.write(root.resolve(fileName), content);
            return fileName;
        } catch (IOException e) {
            throw new InvalidPhotoException("The upload failed. Please try again.");
        }
    }

    @Override
    public void delete(String fileName) {
        try {
            Files.deleteIfExists(inside(fileName));
        } catch (IOException | IllegalArgumentException e) {
            // Nothing more we can do. A leftover file is harmless.
        }
    }

    @Override
    public Optional<Resource> load(String fileName) {
        try {
            Path file = inside(fileName);
            return Files.isReadable(file) ? Optional.of(new FileSystemResource(file)) : Optional.empty();
        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }
    }

    /** Makes sure the name cannot point outside the upload folder (for example "../secret"). */
    private Path inside(String fileName) {
        Path file = root.resolve(fileName).normalize();
        if (!file.startsWith(root)) {
            throw new IllegalArgumentException("Not a file in the upload folder.");
        }
        return file;
    }
}
