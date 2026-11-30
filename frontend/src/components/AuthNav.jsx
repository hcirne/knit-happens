import { Link, useNavigate } from "react-router";
import { useAuth } from "../auth/authContext.js";

/** Login state for the header: links for visitors, name and logout button for users. */
export default function AuthNav() {
  const { user, loading, logout } = useAuth();
  const navigate = useNavigate();

  if (loading) return null;

  if (!user) {
    return (
      <nav className="auth-nav" aria-label="Account">
        <Link to="/login">Log in</Link>
        <Link to="/register">Create account</Link>
      </nav>
    );
  }

  async function handleLogout() {
    await logout();
    navigate("/");
  }

  return (
    <div className="auth-nav">
      <span>Hi, {user.username}</span>
      <button type="button" onClick={handleLogout}>
        Log out
      </button>
    </div>
  );
}
