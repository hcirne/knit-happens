package com.knithappens.steps;
 
import static org.junit.jupiter.api.Assertions.assertNotNull;
 
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpSession;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Pattern;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
 
/**
 * One World per scenario: what "the user" typed, the login, and the last answer of the API.
 * It talks to the real controllers through MockMvc and behaves like a browser:
 * it first reads the XSRF-TOKEN cookie and then sends it back in the X-XSRF-TOKEN header,
 * and it keeps the login session between requests.
 */
@Component
// "cucumber-glue" = one new World per scenario. No proxy: a proxy would hide the public fields (form, status, body).
@Scope("cucumber-glue")
public class World {
 
    public static final String DEFAULT_PASSWORD = "Secret123!";
    private static final Pattern VALID_EMAIL = Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
 
    private final MockMvc mockMvc;
    private final String runId = UUID.randomUUID().toString().substring(0, 6);
 
    /** What the user typed into the form. */
    public final Map<String, String> form = new LinkedHashMap<>();
 
    /** The photos the user chose in the upload field (UC-04). */
    public final List<MockMultipartFile> photos = new ArrayList<>();
 
    /** The id of the account the user is logged in with (set by the login step). */
    public Long userId;

    /** The project the user is looking at (UC-05). */
    public Long projectId;
 
    public int status;
    public String body = "";
    private Cookie csrfCookie;
    private Cookie sessionCookie;
    private MockHttpSession session;
 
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
        session = null;
        userId = null;
    }
 
    public void postJson(String path, String json) throws Exception {
        ensureCsrfCookie();
        MockHttpServletRequestBuilder request = MockMvcRequestBuilders.post(path)
                .contentType(MediaType.APPLICATION_JSON)
                .content(json)
                .header("X-XSRF-TOKEN", csrfCookie.getValue());
        request.cookie(sessionCookie == null ? new Cookie[] {csrfCookie} : new Cookie[] {csrfCookie, sessionCookie});
        if (session != null) {
            request.session(session);
        }
        remember(mockMvc.perform(request).andReturn());
    }
 
    /** Sends a form with files, like the browser does for the share form (UC-04). */
    public void postMultipart(String path, Map<String, String> fields, List<MockMultipartFile> files) throws Exception {
        ensureCsrfCookie();
        var request = MockMvcRequestBuilders.multipart(path);
        for (MockMultipartFile file : files) {
            request.file(file);
        }
        for (Map.Entry<String, String> field : fields.entrySet()) {
            request.param(field.getKey(), field.getValue());
        }
        request.header("X-XSRF-TOKEN", csrfCookie.getValue());
        request.cookie(sessionCookie == null ? new Cookie[] {csrfCookie} : new Cookie[] {csrfCookie, sessionCookie});
        if (session != null) {
            request.session(session);
        }
        remember(mockMvc.perform(request).andReturn());
    }
 
    public void get(String path) throws Exception {
        MockHttpServletRequestBuilder request = MockMvcRequestBuilders.get(path);
        if (sessionCookie != null) {
            request.cookie(sessionCookie);
        }
        if (session != null) {
            request.session(session);
        }
        remember(mockMvc.perform(request).andReturn());
    }
 
    /** Like a browser after login: keep the session of the last answer. */
    public void keepSessionFromLastAnswer(MvcResult result) {
        Cookie cookie = result.getResponse().getCookie("JSESSIONID");
        if (cookie != null) {
            sessionCookie = cookie;
        }
        // MockMvc does not send a Set-Cookie header for the session, so keep the session object itself.
        HttpSession current = result.getRequest().getSession(false);
        if (current instanceof MockHttpSession mockSession) {
            session = mockSession;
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
 