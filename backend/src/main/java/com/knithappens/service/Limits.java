package com.knithappens.service;

/**
 * All business limits in one place (Section 7 of the rebuild plan).
 * The values are proposals until the team has confirmed them.
 */
public final class Limits {

    private Limits() {
    }

    // Accounts (UC1, UC2)
    public static final int EMAIL_MAX = 254;
    // Empty is allowed by the pattern on purpose: @NotBlank reports empty values with its own message.
    public static final String EMAIL_PATTERN = "^$|^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$";
    public static final String USERNAME_PATTERN = "^$|^[A-Za-z0-9._-]{3,30}$";
    public static final int USERNAME_MIN = 3;
    public static final int USERNAME_MAX = 30;
    public static final int PASSWORD_MIN = 8;
    public static final int PASSWORD_MAX = 72; // BCrypt only uses the first 72 bytes

    // Projects (UC3, UC4)
    public static final int TITLE_MAX = 100;
    public static final int DESCRIPTION_MAX = 2000;
    public static final int MAX_PHOTOS = 5;
    public static final long MAX_PHOTO_BYTES = 5L * 1024 * 1024;
    public static final int FEED_PAGE_SIZE = 50;

    // Comments (UC5)
    public static final int COMMENT_MAX = 500;

    // Session (UC2): configured as server.servlet.session.timeout=7d in application.properties
    public static final int SESSION_DAYS = 7;
}
