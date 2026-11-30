package com.knithappens.steps;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.knithappens.repository.UserRepository;
import io.cucumber.java.en.Then;

/** UC1: Create account. The checks look at the API answer AND at the real database. */
public class CreateAccountSteps {

    private final World world;
    private final UserRepository users;

    public CreateAccountSteps(World world, UserRepository users) {
        this.world = world;
        this.users = users;
    }

    @Then("the system should create my account")
    public void theSystemShouldCreateMyAccount() {
        assertEquals(201, world.status, world.body);
        String email = world.form.get("email").toLowerCase();
        assertTrue(users.existsByEmail(email), "no account with this email in the database");
    }

    @Then("I should see a confirmation message")
    public void iShouldSeeAConfirmationMessage() {
        assertTrue(world.body.contains("Account created successfully."), world.body);
    }

    @Then("I should see an error that the email is already used")
    public void iShouldSeeAnErrorThatTheEmailIsAlreadyUsed() {
        assertEquals(409, world.status, world.body);
        assertTrue(world.body.contains("already registered"), world.body);
    }

    @Then("I should see a validation error")
    public void iShouldSeeAValidationError() {
        assertEquals(400, world.status, world.body);
        assertTrue(world.body.contains("\"error\""), world.body);
        assertTrue(world.body.contains("\"fields\""), "the answer should say which fields are wrong: " + world.body);
    }

    /** UC1 A2: the answer names the password field and states the rule (at least 8 characters). */
    @Then("I should see the password rules")
    public void iShouldSeeThePasswordRules() {
        assertEquals(400, world.status, world.body);
        assertTrue(world.body.contains("\"password\""), "the password field should be marked: " + world.body);
        assertTrue(world.body.contains("Use at least 8 characters."), world.body);
    }

    @Then("no new account should be created")
    public void noNewAccountShouldBeCreated() {
        assertTrue(world.status >= 400, "the request should have been refused, but got " + world.status);
        String username = world.form.get("username");
        assertFalse(users.existsByUsername(username), "an account was created for " + username);
    }
}
