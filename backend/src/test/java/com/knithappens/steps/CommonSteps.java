package com.knithappens.steps;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import java.util.LinkedHashMap;
import java.util.Map;

/** Steps shared by several features (UC1, UC2, ...): what the user types and where they are. */
public class CommonSteps {

    private final World world;

    public CommonSteps(World world) {
        this.world = world;
    }

    @Given("I am not logged in")
    public void iAmNotLoggedIn() {
        world.forgetLogin();
    }

    /** The pages belong to the UI. At API level, "being on a page" needs no action. */
    @Given("I am on the {string} page")
    public void iAmOnThePage(String page) {
        // nothing to do
    }

    @Given("an account with the email {string} exists")
    public void anAccountWithTheEmailExists(String email) throws Exception {
        Map<String, String> account = new LinkedHashMap<>();
        account.put("email", world.email(email));
        account.put("username", world.username("existing"));
        account.put("password", World.DEFAULT_PASSWORD);
        world.postJson("/api/auth/register", World.json(account));
        assertEquals(201, world.status, "could not create the account for this scenario: " + world.body);
    }

    @When("I enter the email {string}")
    public void iEnterTheEmail(String email) {
        world.form.put("email", world.email(email));
    }

    @When("I enter the username {string}")
    public void iEnterTheUsername(String name) {
        world.form.put("username", world.username(name));
    }

    @When("I enter a valid password")
    public void iEnterAValidPassword() {
        world.form.put("password", World.DEFAULT_PASSWORD);
    }

    @When("I enter the password {string}")
    public void iEnterThePassword(String password) {
        world.form.put("password", password);
    }
}
