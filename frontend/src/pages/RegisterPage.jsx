import { useState } from "react";
import { Link, Navigate, useNavigate } from "react-router";
import { ApiError, register } from "../api/authApi.js";
import { useAuth } from "../auth/authContext.js";
import FormField from "../components/FormField.jsx";

/** UC1: Create account. The server decides what is valid. This page only shows its answer. */
export default function RegisterPage() {
  const navigate = useNavigate();
  const { user } = useAuth();
  const [values, setValues] = useState({ email: "", username: "", password: "" });
  const [fieldErrors, setFieldErrors] = useState({});
  const [formError, setFormError] = useState("");
  const [emailTaken, setEmailTaken] = useState(false);
  const [submitting, setSubmitting] = useState(false);

  if (user) return <Navigate to="/" replace />;

  function handleChange(event) {
    setValues((current) => ({ ...current, [event.target.name]: event.target.value }));
  }

  async function handleSubmit(event) {
    event.preventDefault();
    setSubmitting(true);
    setFieldErrors({});
    setFormError("");
    setEmailTaken(false);
    try {
      const result = await register(values.email, values.username, values.password);
      navigate("/login", { state: { message: result.message } });
    } catch (error) {
      if (error instanceof ApiError) {
        setFieldErrors(error.fields);
        if (Object.keys(error.fields).length === 0) setFormError(error.message);
        setEmailTaken(error.status === 409);
      } else {
        setFormError("The server cannot be reached. Please try again.");
      }
    } finally {
      setSubmitting(false);
    }
  }

  return (
    <main className="auth-card">
      <h1>Create account</h1>
      <p className="auth-intro">Share your projects and comment on others.</p>

      <form onSubmit={handleSubmit} noValidate>
        <FormField
          id="email"
          label="Email"
          type="email"
          autoComplete="email"
          value={values.email}
          onChange={handleChange}
          error={fieldErrors.email}
          required
        />
        <FormField
          id="username"
          label="Username"
          autoComplete="username"
          value={values.username}
          onChange={handleChange}
          error={fieldErrors.username}
          hint="3 to 30 characters: letters, digits, . _ or -"
          required
        />
        <FormField
          id="password"
          label="Password"
          type="password"
          autoComplete="new-password"
          value={values.password}
          onChange={handleChange}
          error={fieldErrors.password}
          hint="At least 8 characters."
          required
        />

        {formError && (
          <p className="form-error" role="alert">
            {formError}
            {emailTaken && (
              <>
                {" "}
                <Link to="/login">Log in</Link>
              </>
            )}
          </p>
        )}

        <button type="submit" className="button" disabled={submitting}>
          {submitting ? "Creating..." : "Create account"}
        </button>
      </form>

      <p className="auth-switch">
        Already have an account? <Link to="/login">Log in</Link>
      </p>
    </main>
  );
}
