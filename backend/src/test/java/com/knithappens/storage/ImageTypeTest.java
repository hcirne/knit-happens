package com.knithappens.storage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.charset.StandardCharsets;
import java.util.Optional;
import org.junit.jupiter.api.Test;

/** The format check looks at the first bytes of a file, not at its name. */
class ImageTypeTest {

    @Test
    void recognisesJpeg() {
        byte[] bytes = {(byte) 0xFF, (byte) 0xD8, (byte) 0xFF, (byte) 0xE0, 0, 0};
        assertEquals(Optional.of(ImageType.JPEG), ImageType.detect(bytes));
    }

    @Test
    void recognisesPng() {
        byte[] bytes = {(byte) 0x89, 'P', 'N', 'G', 0x0D, 0x0A, 0x1A, 0x0A, 0, 0};
        assertEquals(Optional.of(ImageType.PNG), ImageType.detect(bytes));
    }

    @Test
    void recognisesWebp() {
        byte[] bytes = "RIFF\u0000\u0000\u0000\u0000WEBPVP8 ".getBytes(StandardCharsets.ISO_8859_1);
        assertEquals(Optional.of(ImageType.WEBP), ImageType.detect(bytes));
    }

    @Test
    void refusesTextThatPretendsToBeAnImage() {
        byte[] bytes = "this is only text".getBytes(StandardCharsets.UTF_8);
        assertTrue(ImageType.detect(bytes).isEmpty());
    }

    @Test
    void refusesEmptyAndTooShortFiles() {
        assertTrue(ImageType.detect(new byte[0]).isEmpty());
        assertTrue(ImageType.detect(new byte[] {(byte) 0xFF, (byte) 0xD8}).isEmpty());
    }

    @Test
    void refusesOtherRiffFilesLikeWav() {
        byte[] bytes = "RIFF\u0000\u0000\u0000\u0000WAVEfmt ".getBytes(StandardCharsets.ISO_8859_1);
        assertTrue(ImageType.detect(bytes).isEmpty());
    }

    @Test
    void findsTheTypeByFileExtension() {
        assertEquals(Optional.of(ImageType.PNG), ImageType.fromExtension("png"));
        assertTrue(ImageType.fromExtension("gif").isEmpty());
    }
}
