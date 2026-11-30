package com.knithappens.steps;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.knithappens.model.Category;
import com.knithappens.repository.ProjectRepository;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Base64;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.springframework.mock.web.MockMultipartFile;

/** UC-04: Share project. The checks look at the API answer AND at the real database. */
public class ShareProjectSteps {

    /** A real 1x1 pixel PNG image. */
    private static final byte[] VALID_PNG = Base64.getDecoder().decode(
            "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAYAAAAfFcSJAAAADUlEQVR42mP8z8BQDwAEhQGAhKmMIQAAAABJRU5ErkJggg==");

    private static final Pattern FIRST_ID = Pattern.compile("\"id\":(\\d+)");

    private final World world;
    private final ProjectRepository projects;
    private Long createdProjectId;

    public ShareProjectSteps(World world, ProjectRepository projects) {
        this.world = world;
        this.projects = projects;
    }

    @When("I enter the title {string}")
    public void iEnterTheTitle(String title) {
        world.form.put("title", title);
    }

    @When("I enter the description {string}")
    public void iEnterTheDescription(String description) {
        world.form.put("description", description);
    }

    /** The feature uses the label the user sees ("Sweaters"). The API receives the category name. */
    @When("I choose the category {string}")
    public void iChooseTheCategory(String label) {
        Category chosen = Arrays.stream(Category.values())
                .filter(category -> category.getLabel().equalsIgnoreCase(label))
                .findFirst()
                .orElseThrow(() -> new AssertionError("Unknown category: " + label));
        world.form.put("category", chosen.name());
    }

    @When("I leave the description empty")
    public void iLeaveTheDescriptionEmpty() {
        world.form.put("description", "");
    }

    @When("I upload a valid photo")
    public void iUploadAValidPhoto() {
        world.photos.add(new MockMultipartFile("photos", "scarf.png", "image/png", VALID_PNG));
    }

    /** A text file that pretends to be a JPG: the server must look at the content, not the name. */
    @When("I upload a file that is not a valid photo")
    public void iUploadAFileThatIsNotAValidPhoto() {
        world.photos.add(new MockMultipartFile("photos", "fake.jpg", "image/jpeg",
                "this is only text, not an image".getBytes(StandardCharsets.UTF_8)));
    }

    @Then("the system should save the project")
    public void theSystemShouldSaveTheProject() {
        assertEquals(201, world.status, world.body);
        Matcher matcher = FIRST_ID.matcher(world.body);
        assertTrue(matcher.find(), "the answer has no project id: " + world.body);
        createdProjectId = Long.valueOf(matcher.group(1));
        assertTrue(projects.existsById(createdProjectId), "the project is not in the database");
        assertEquals(1, projects.countByAuthorId(world.userId), "this user should have exactly one project");
    }

    @Then("I should see {string} in the project feed")
    public void iShouldSeeInTheProjectFeed(String title) throws Exception {
        assertNotNull(createdProjectId, "the project was not saved in this scenario");
        world.get("/api/projects");
        assertEquals(200, world.status, world.body);
        assertTrue(world.body.contains("\"id\":" + createdProjectId), "the new project is not in the feed");
        assertTrue(world.body.contains("\"title\":\"" + title + "\""), "the title is not in the feed: " + world.body);
    }

    @Then("the system should mark the missing fields")
    public void theSystemShouldMarkTheMissingFields() {
        assertEquals(400, world.status, world.body);
        assertTrue(world.body.contains("\"fields\""), "the answer should say which fields are wrong: " + world.body);
        assertTrue(world.body.contains("\"description\":\"Enter a description.\""), world.body);
    }

    @Then("I should see an upload error")
    public void iShouldSeeAnUploadError() {
        assertEquals(400, world.status, world.body);
        assertTrue(world.body.contains("Photos must be JPG, PNG or WebP"), world.body);
    }

    @Then("the project should not be saved")
    public void theProjectShouldNotBeSaved() {
        // After "Cancel" nothing was sent at all, so the status is not checked here.
        assertEquals(0, projects.countByAuthorId(world.userId), "a project was saved although it should not be");
    }
}
