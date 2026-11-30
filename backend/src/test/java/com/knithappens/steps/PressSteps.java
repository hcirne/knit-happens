package com.knithappens.steps;

import static org.junit.jupiter.api.Assertions.fail;

import io.cucumber.java.en.When;

/** One step for all buttons. Each button sends what the matching screen would send. */
public class PressSteps {

    private final World world;

    public PressSteps(World world) {
        this.world = world;
    }

    @When("I press {string}")
    public void iPress(String button) throws Exception {
        switch (button) {
            case "Create account" -> world.postJson("/api/auth/register", World.json(world.form));
            // Add "Log in", "Publish" and "Post" here when UC2, UC4 and UC5 are implemented.
            default -> fail("No API call is defined for the button \"" + button + "\" yet.");
        }
    }
}
