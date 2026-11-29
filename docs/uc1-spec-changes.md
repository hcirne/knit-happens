# UC1 specification: changes for the same PR as the feature file

Replace the matching parts of the UC1 use case document (`docs/W4_UseCases/...`). The messages are exactly
the strings the backend sends and the `.feature` file checks. The use case document breaks any tie, so apply
this text there first.

## 2.4 Alternative Flows (replace)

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

## 2.3 Basic Flow, step 7 (replace)
7. The system shows the confirmation "Account created successfully." and offers to log in.

## 3. Special Requirements (replace)
- Passwords are never stored in plain text.
- Password rules: at least 8 and at most 72 characters (*proposal until the team confirms it*).
- Usernames must be unique (case-sensitive) and have 3 to 30 characters: letters, digits, `.`, `_`, `-`.
- Emails are unique. They are compared and stored in lower case.
- Data is sent over an encrypted connection (HTTPS).

## Feature file
`docs/features/uc1_create_account.feature` now has four scenarios (main flow, A3, A1, A2) and no `@wip` tag.
Scenario "The password is too weak" uses two new steps: `I enter the password {string}` and
`I should see the password rules`.
