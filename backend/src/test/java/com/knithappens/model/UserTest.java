package com.knithappens.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.knithappens.exception.ValidationException;
import org.junit.jupiter.api.Test;

class UserTest {

    @Test
    void storesEmailInLowerCaseAndTrimsUsername() {
        User user = new User("  woolwizard ", "Knitter@Example.COM", "hash");
        assertEquals("knitter@example.com", user.getEmail());
        assertEquals("woolwizard", user.getUsername());
    }

    @Test
    void refusesMissingPasswordHash() {
        assertThrows(ValidationException.class, () -> new User("woolwizard", "a@b.de", " "));
    }
}
