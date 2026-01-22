import { createContext, useCallback, useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";

export const AuthContext = createContext();

export const AuthContextProvider = ({ children }) => {
  const [user, setUser] = useState(null);
  const [loading, setLoading] = useState(true);
  const navigate = useNavigate();

  const checkAuth = useCallback(async () => {
    setLoading(true);
    try {
      const response = await fetch("/api/employes/me", {
        credentials: "include",
      });

      if (response.ok) {
        const data = await response.json();
        setUser(data);
        console.log("User:", data);
      } else {
        setUser(null);
        console.log("Non authentifié:", response.status);
      }
    } catch (err) {
      setUser(null);
      console.error("Auth error:", err);
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => {
    checkAuth();
  }, [checkAuth]);

  const logout = useCallback(async () => {
    try {
      await fetch("/api/auth/logout", {
        method: "POST",
        credentials: "include",
        headers: {
          "Content-Type": "application/json",
        },
      });
    } catch (error) {
      console.warn("Logout network error:", error);
    } finally {
      setUser(null);
      navigate("/login", { replace: true });
      console.log("Logout OK");
    }
  }, []);

  const value = {
    user,
    loading,
    isAuthenticated: !!user,
    checkAuth,
    logout,
    setUser,
  };

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
};
