import { createContext, useCallback, useEffect, useState } from "react";
import { postRequest } from "../utils/services";
import { useNavigate } from "react-router-dom";

export const AuthContext = createContext();
const baseUrl = import.meta.env.VITE_BASE_URL;

export const AuthContextProvider = ({ children }) => {
  return <AuthContext.Provider value={{}}>{children}</AuthContext.Provider>;
};
