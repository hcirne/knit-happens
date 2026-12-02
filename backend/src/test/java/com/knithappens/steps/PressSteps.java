package com.knithappens.steps;

import static org.junit.jupiter.api.Assertions.fail;

import io.cucumber.java.en.When;
import java.util.LinkedHashMap;
import java.util.Map;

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
            case "Publish" -> {
                // The share form always sends a category (the dropdown has one selected).
                Map<String, String> fields = new LinkedHashMap<>(world.form);
                fields.putIfAbsent("category", "SWEATERS");
                world.postMultipart("/api/projects", fields, world.photos);
            }
            // "Cancel" only leaves the page. Nothing is sent to the server, so there is nothing to call.
            case "Cancel" -> world.photos.clear();
            case "Log in" -> world.postJson("/api/auth/login", World.json(world.form));
            case "Post" -> world.postJson("/api/projects/" + world.projectId + "/comments", World.json(world.form));
            default -> fail("No API call is defined for the button \"" + button + "\" yet.");
        }
    }
}
