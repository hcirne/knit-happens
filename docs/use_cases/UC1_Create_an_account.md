# UC1: Create account

**Type:** CRUD – Create (creates a user account)
**Primary actor:** Visitor (a Platform User without an account)
**Related use cases:** UC2 (the new user can then log in)

## 1. Use-Case Name
Create account

### 1.1 Brief Description
A Visitor registers by entering an email, a username and a password. The system validates the data, creates the account, and confirms it. The new Registered User can then log in, share projects and comment.

Behavior as executable scenarios: [UC1 feature file](../features/uc1_create_account.feature)

## 2. Flow of Events

### 2.1 Wireframe
![UC1 wireframe – registration form](wireframes/uc1-create-account.png)

### 2.2 Activity Diagram
![UC1 activity diagram](diagrams/uc1-create-account.png)

### 2.3 Basic Flow
1. The Visitor opens the registration page.
2. The system shows the registration form (email, username, password).
3. The Visitor enters the data and selects "Create account".
4. The system validates the data.
5. The system checks that the email is not already registered.
6. The system creates the account and stores the password in hashed form.
7. The system shows the confirmation "Account created successfully." and offers to log in.
8. The use case ends.

### 2.4 Alternative Flows

**A1: Data is invalid or incomplete** (at step 4)
1. The system marks each invalid field with its own message:
   - email empty or not an address (for example without "@"): "Enter a valid email."
   - username empty: "Enter a username."
   - username not 3 to 30 characters of letters, digits, `.`, `_` or `-`: "Use 3 to 30 characters: letters, digits, . _ or -"
2. The flow continues at step 3.

**A2: Password is too weak** (at step 4)
1. The system marks the password field and explains the rule: "Use at least 8 characters." (A password longer than 72 characters is refused with "Use at most 72 characters.")
2. The flow continues at step 3.

**A3: Email already registered** (at step 5)
1. The system shows the error "This email is already registered. Try logging in." and offers to log in.
2. If the username is taken instead, the system shows "This username is already taken."
3. The Visitor either continues at step 3 with other data, or the use case ends and UC2 can be started.

## 3. Special Requirements
- Passwords are never stored in plain text.
- Password rules: at least 8 and at most 72 characters (*proposal until the team confirms it*).
- Usernames must be unique (case-sensitive) and have 3 to 30 characters: letters, digits, `.`, `_`, `-`.
- Emails are unique. They are compared and stored in lower case.
- Data is sent over an encrypted connection (HTTPS).

## 4. Preconditions
- The user is not logged in.
- No account with the entered email exists yet.

## 5. Postconditions
- **Success:** An account with the role Registered User exists, and the user can log in.
- **Failure (A1 to A3 without retry):** No account is created.

## 6. Extension Points
None.
