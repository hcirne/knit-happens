// Calls to the auth endpoints of the Spring Boot backend (UC1, UC2).
// Login state is an HttpOnly session cookie, so every call sends credentials.
// POST requests also need the CSRF header: Spring sets an XSRF-TOKEN cookie
// that JavaScript may read, and we send its value back as X-XSRF-TOKEN.

export class ApiError extends Error {
  constructor(status, message, fields = {}) {
    super(message);
    this.name = "ApiError";
    this.status = status;
    this.fields = fields; // { email: "Enter a valid email.", ... } for validation errors
  }
}

function readCookie(name) {
  const match = document.cookie.match(new RegExp(`(?:^|; )${name}=([^;]*)`));
  return match ? decodeURIComponent(match[1]) : null;
}

// The server sends the XSRF-TOKEN cookie on any GET. If it is missing, fetch one first.
async function ensureCsrfCookie() {
  if (!readCookie("XSRF-TOKEN")) {
    await fetch("/api/auth/me", { credentials: "include" });
  }
}

async function request(method, path, body) {
  const headers = { Accept: "application/json" };
  const options = { method, headers, credentials: "include" };

  if (method !== "GET") {
    await ensureCsrfCookie();
    const token = readCookie("XSRF-TOKEN");
    if (token) headers["X-XSRF-TOKEN"] = token;
  }
  if (body !== undefined) {
    headers["Content-Type"] = "application/json";
    options.body = JSON.stringify(body);
  }

  const response = await fetch(path, options);
  const data = response.status === 204 ? null : await response.json().catch(() => null);

  if (!response.ok) {
    throw new ApiError(
      response.status,
      data?.error ?? "Something went wrong. Please try again.",
      data?.fields ?? {},
    );
  }
  return data;
}

/** Returns { id, username } or null when nobody is logged in. */
export async function getCurrentUser() {
  const data = await request("GET", "/api/auth/me");
  return data.user;
}

/** UC1. Resolves with { message, user }. */
export function register(email, username, password) {
  return request("POST", "/api/auth/register", { email, username, password });
}

/** UC2. Resolves with the logged-in user { id, username }. */
export async function login(email, password) {
  const data = await request("POST", "/api/auth/login", { email, password });
  return data.user;
}

export function logout() {
  return request("POST", "/api/auth/logout");
}
