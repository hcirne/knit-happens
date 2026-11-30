package com.knithappens.storage;

import java.util.Optional;
import org.springframework.core.io.Resource;

/**
 * Where photo files are kept. The rest of the app only knows this interface, so the local
 * folder can later be replaced (for example by cloud storage) without touching the use cases.
 */
public interface PhotoStorage {

    /** Stores the bytes under a new generated name and returns that name (for example "3f2a....png"). */
    String save(byte[] content, ImageType type);

    /** Removes a stored file. Does nothing if it does not exist. */
    void delete(String fileName);

    /** The stored file, or empty if there is none with this name. */
    Optional<Resource> load(String fileName);
}
