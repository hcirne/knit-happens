package com.knithappens.steps;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.knithappens.model.Category;
import com.knithappens.model.Project;
import com.knithappens.model.User;
import com.knithappens.repository.ProjectRepository;
import com.knithappens.repository.UserRepository;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

/** UC-03: Explore projects. The data is created directly in the database, like earlier users would have. */
public class ExploreProjectsSteps {

    private final World world;
    private final UserRepository users;
    private final ProjectRepository projects;

    private Project seeded;
    private String creatorName;

    public ExploreProjectsSteps(World world, UserRepository users, ProjectRepository projects) {
        this.world = world;
        this.users = users;
        this.projects = projects;
    }

    @Given("there are shared projects")
    public void thereAreSharedProjects() {
        creatorName = world.username("creator");
        User creator = users.save(new User(creatorName, world.email("creator@example.com"), "not-a-real-hash"));
        Project project = new Project(creator, world.username("Seaside sweater"), "Top-down raglan in light merino.",
                Category.SWEATERS);
        project.addPhoto("11111111-1111-1111-1111-111111111111.png");
        seeded = projects.save(project);
    }

    /** Empties the table, so the empty-state flow can be tested. The database removes photos and comments too. */
    @Given("there are no shared projects")
    public void thereAreNoSharedProjects() {
        projects.deleteAllInBatch();
    }

    @When("I open the project feed")
    public void iOpenTheProjectFeed() throws Exception {
        world.get("/api/projects");
    }

    /** Someone deletes the project after the feed was shown (UC3, alternative flow A2). */
    @When("the project I want to open was removed")
    public void theProjectIWantToOpenWasRemoved() {
        assertNotNull(seeded, "this scenario has no project to remove");
        projects.deleteById(seeded.getId());
    }

    @When("I select a project")
    public void iSelectAProject() throws Exception {
        assertNotNull(seeded, "this scenario has no project to select");
        world.get("/api/projects/" + seeded.getId());
    }

    @Then("I should see project cards with photo, title and creator")
    public void iShouldSeeProjectCards() {
        assertEquals(200, world.status, world.body);
        assertTrue(world.body.contains("\"coverUrl\":\"/api/uploads/"), "no photo on the cards: " + world.body);
        assertTrue(world.body.contains("\"title\":\"" + seeded.getTitle() + "\""), "title missing: " + world.body);
        assertTrue(world.body.contains("\"username\":\"" + creatorName + "\""), "creator missing: " + world.body);
    }

    @Then("I should see the project details")
    public void iShouldSeeTheProjectDetails() {
        assertEquals(200, world.status, world.body);
        assertTrue(world.body.contains("\"title\":\"" + seeded.getTitle() + "\""), world.body);
        assertTrue(world.body.contains("Top-down raglan in light merino."), "description missing: " + world.body);
        assertTrue(world.body.contains("\"photoUrls\":[\"/api/uploads/"), "photos missing: " + world.body);
    }

    @Then("I should see an error that the project is no longer available")
    public void iShouldSeeAnErrorThatTheProjectIsNoLongerAvailable() {
        assertEquals(404, world.status, world.body);
        assertTrue(world.body.contains("This project is no longer available."), world.body);
    }

    /** The page then goes back to the feed. For the API this means the feed can still be loaded. */
    @Then("I should see the project feed")
    public void iShouldSeeTheProjectFeed() throws Exception {
        world.get("/api/projects");
        assertEquals(200, world.status, world.body);
        assertTrue(world.body.contains("\"projects\":["), world.body);
    }

    /** The message text itself belongs to the page (React). The API answers with an empty list. */
    @Then("I should see an empty-state message")
    public void iShouldSeeAnEmptyStateMessage() {
        assertEquals(200, world.status, world.body);
        assertTrue(world.body.contains("\"projects\":[]"), "the feed should be empty: " + world.body);
    }
}
