package com.knithappens.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.knithappens.exception.InvalidPhotoException;
import com.knithappens.exception.ValidationException;
import com.knithappens.service.Limits;
import org.junit.jupiter.api.Test;

/** Plain unit tests: no Spring, no database, run in milliseconds. */
class ProjectTest {

    private final User author = new User("woolwizard", "knitter@example.com", "hash");

    @Test
    void trimsTitleAndDescription() {
        Project project = new Project(author, "  Cozy scarf  ", " My first cable pattern ", Category.SHAWLS);
        assertEquals("Cozy scarf", project.getTitle());
        assertEquals("My first cable pattern", project.getDescription());
    }

    @Test
    void namesEveryWrongField() {
        ValidationException error = assertThrows(ValidationException.class,
                () -> new Project(author, " ", "", null));
        assertTrue(error.getFields().containsKey("title"));
        assertTrue(error.getFields().containsKey("description"));
        assertTrue(error.getFields().containsKey("category"));
    }

    @Test
    void rejectsTooLongTitle() {
        String tooLong = "x".repeat(Limits.TITLE_MAX + 1);
        assertThrows(ValidationException.class, () -> new Project(author, tooLong, "text", Category.HATS));
    }

    @Test
    void numbersPhotosInOrder() {
        Project project = new Project(author, "Hat", "Warm", Category.HATS);
        project.addPhoto("a.jpg");
        project.addPhoto("b.png");
        assertEquals(0, project.getPhotos().get(0).getPosition());
        assertEquals(1, project.getPhotos().get(1).getPosition());
    }

    @Test
    void acceptsFivePhotosButNotSix() {
        Project project = new Project(author, "Hat", "Warm", Category.HATS);
        for (int i = 0; i < Limits.MAX_PHOTOS; i++) {
            project.addPhoto("photo" + i + ".jpg");
        }
        assertThrows(InvalidPhotoException.class, () -> project.addPhoto("photo6.jpg"));
        assertEquals(Limits.MAX_PHOTOS, project.getPhotos().size());
    }
}
