import { createContext, useContext } from "react";

export const AuthContext = createContext(null);

/** { user, loading, login(email, password), logout() } for any component below AuthProvider. */
export function useAuth() {
  const value = useContext(AuthContext);
  if (!value) throw new Error("useAuth must be used inside <AuthProvider>.");
  return value;
}
