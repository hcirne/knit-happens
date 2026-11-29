package com.knithappens.steps;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import io.cucumber.spring.ScenarioScope;
import jakarta.servlet.http.Cookie;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Pattern;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

/**
 * One World per scenario: what "the user" typed, the login cookies, and the last answer of the API.
 * It talks to the real controllers through MockMvc and behaves like a browser:
 * it first reads the XSRF-TOKEN cookie and then sends it back in the X-XSRF-TOKEN header.
 */
@Component
@ScenarioScope
public class World {

    public static final String DEFAULT_PASSWORD = "Secret123!";
    private static final Pattern VALID_EMAIL = Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");

    private final MockMvc mockMvc;
    private final String runId = UUID.randomUUID().toString().substring(0, 6);

    /** What the user typed into the form. */
    public final Map<String, String> form = new LinkedHashMap<>();

    public int status;
    public String body = "";
    private Cookie csrfCookie;
    private Cookie sessionCookie;

    public World(MockMvc mockMvc) {
        this.mockMvc = mockMvc;
    }

    /** Every email and username gets a unique ending, so scenarios never collide. */
    public String email(String email) {
        return VALID_EMAIL.matcher(email).matches()
                ? email.replace("@", "+" + runId + "@")
                : email; // leave deliberately invalid emails as they are
    }

    public String username(String name) {
        return name + "_" + runId;
    }

    public void forgetLogin() {
        sessionCookie = null;
    }

    public void postJson(String path, String json) throws Exception {
        ensureCsrfCookie();
        MockHttpServletRequestBuilder request = MockMvcRequestBuilders.post(path)
                .contentType(MediaType.APPLICATION_JSON)
                .content(json)
                .header("X-XSRF-TOKEN", csrfCookie.getValue());
        request.cookie(sessionCookie == null ? new Cookie[] {csrfCookie} : new Cookie[] {csrfCookie, sessionCookie});
        remember(mockMvc.perform(request).andReturn());
    }

    public void get(String path) throws Exception {
        MockHttpServletRequestBuilder request = MockMvcRequestBuilders.get(path);
        if (sessionCookie != null) {
            request.cookie(sessionCookie);
        }
        remember(mockMvc.perform(request).andReturn());
    }

    /** Like a browser after login: keep the session cookie of the last answer. */
    public void keepSessionFromLastAnswer(MvcResult result) {
        Cookie session = result.getResponse().getCookie("JSESSIONID");
        if (session != null) {
            sessionCookie = session;
        }
    }

    private void ensureCsrfCookie() throws Exception {
        if (csrfCookie == null) {
            MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/api/auth/me")).andReturn();
            csrfCookie = result.getResponse().getCookie("XSRF-TOKEN");
            assertNotNull(csrfCookie, "The server did not send an XSRF-TOKEN cookie");
        }
    }

    private void remember(MvcResult result) throws Exception {
        MockHttpServletResponse response = result.getResponse();
        status = response.getStatus();
        body = response.getContentAsString(StandardCharsets.UTF_8);
        keepSessionFromLastAnswer(result);
    }

    /** Builds a small JSON object from key/value pairs. Values are plain strings. */
    public static String json(Map<String, String> values) {
        StringBuilder out = new StringBuilder("{");
        boolean first = true;
        for (Map.Entry<String, String> entry : values.entrySet()) {
            if (!first) {
                out.append(',');
            }
            first = false;
            out.append('"').append(escape(entry.getKey())).append("\":");
            out.append(entry.getValue() == null ? "null" : "\"" + escape(entry.getValue()) + "\"");
        }
        return out.append('}').toString();
    }

    private static String escape(String text) {
        return text.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
