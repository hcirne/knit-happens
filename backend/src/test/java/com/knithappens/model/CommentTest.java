package com.knithappens.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.knithappens.exception.ValidationException;
import com.knithappens.service.Limits;
import org.junit.jupiter.api.Test;

class CommentTest {

    private final User author = new User("woolwizard", "knitter@example.com", "hash");
    private final Project project = new Project(author, "Hat", "Warm", Category.HATS);

    @Test
    void trimsTheText() {
        assertEquals("Love the colors!", new Comment(project, author, "  Love the colors!  ").getBody());
    }

    @Test
    void rejectsEmptyComment() {
        assertThrows(ValidationException.class, () -> new Comment(project, author, "   "));
        assertThrows(ValidationException.class, () -> new Comment(project, author, null));
    }

    @Test
    void acceptsExactlyTheMaximumLength() {
        String max = "a".repeat(Limits.COMMENT_MAX);
        assertEquals(Limits.COMMENT_MAX, new Comment(project, author, max).getBody().length());
    }

    @Test
    void rejectsOneCharacterTooMany() {
        String tooLong = "a".repeat(Limits.COMMENT_MAX + 1);
        assertThrows(ValidationException.class, () -> new Comment(project, author, tooLong));
    }
}
