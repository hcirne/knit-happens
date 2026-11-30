package com.knithappens.steps;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.knithappens.repository.UserRepository;
import io.cucumber.java.en.Given;
import java.util.LinkedHashMap;
import java.util.Map;

/** Logs a new account in for use cases that need a registered user (UC-04, later UC-05). */
public class LoginSteps {

    private final World world;
    private final UserRepository users;

    public LoginSteps(World world, UserRepository users) {
        this.world = world;
        this.users = users;
    }

    @Given("I am logged in as a registered user")
    public void iAmLoggedInAsARegisteredUser() throws Exception {
        String email = world.email("knitter@example.com");

        Map<String, String> account = new LinkedHashMap<>();
        account.put("email", email);
        account.put("username", world.username("loggedin"));
        account.put("password", World.DEFAULT_PASSWORD);
        world.postJson("/api/auth/register", World.json(account));
        assertEquals(201, world.status, "could not create the account: " + world.body);

        Map<String, String> credentials = new LinkedHashMap<>();
        credentials.put("email", email);
        credentials.put("password", World.DEFAULT_PASSWORD);
        world.postJson("/api/auth/login", World.json(credentials));
        assertEquals(200, world.status, "could not log in: " + world.body);

        world.userId = users.findByEmail(email.toLowerCase()).orElseThrow().getId();
    }
}
