package com.knithappens.steps;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.knithappens.repository.UserRepository;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * UC-02 Log in. It also has the helper step that logs a new account in
 * for the use cases that need a registered user (UC-04, UC-05).
 */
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

    // ---- What the user types (UC-02) ----

    /** The account from "an account with the email ... exists" uses World.DEFAULT_PASSWORD. */
    @When("I enter my correct password")
    public void iEnterMyCorrectPassword() {
        world.form.put("password", World.DEFAULT_PASSWORD);
    }

    @When("I enter a wrong password")
    public void iEnterAWrongPassword() {
        world.form.put("password", "WrongPassword1!");
    }

    @When("I leave the password empty")
    public void iLeaveThePasswordEmpty() {
        world.form.put("password", "");
    }

    // ---- What the user should see (UC-02) ----

    @Then("I should be logged in")
    public void iShouldBeLoggedIn() throws Exception {
        assertEquals(200, world.status, "the login was not accepted: " + world.body);
        assertTrue(world.body.contains("\"user\":{"), "the login answer has no user: " + world.body);

        // Like the browser after a reload: the session must still know who we are.
        world.get("/api/auth/me");
        assertEquals(200, world.status);
        assertFalse(world.body.contains("\"user\":null"), "the session does not keep the login: " + world.body);
    }

    /**
     * Going to the home page is React's job (LoginPage sends the user to "/").
     * At API level we check that the home page's data, the Explore feed, loads for the logged-in user.
     */
    @Then("I should see the home page")
    public void iShouldSeeTheHomePage() throws Exception {
        world.get("/api/projects");
        assertEquals(200, world.status, "the home page feed did not load: " + world.body);
    }

    @Then("I should see a login error")
    public void iShouldSeeALoginError() {
        assertEquals(401, world.status, "expected a login error: " + world.body);
        assertTrue(world.body.contains("Email or password is incorrect."), "wrong message: " + world.body);
    }

    @Then("I should not be logged in")
    public void iShouldNotBeLoggedIn() throws Exception {
        world.get("/api/auth/me");
        assertEquals(200, world.status);
        assertTrue(world.body.contains("\"user\":null"), "the user is logged in: " + world.body);
    }

    @Then("the system should mark the missing field")
    public void theSystemShouldMarkTheMissingField() {
        assertEquals(400, world.status, "expected a validation error: " + world.body);
        assertTrue(world.body.contains("\"password\":\"Enter your password.\""),
                "the password field is not marked: " + world.body);
    }
}
