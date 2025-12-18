import { createContext, useCallback, useEffect, useState } from "react";
import {
  getRequest,
  postRequest,
  deleteRequest,
  putRequest,
} from "../utils/services";
import { useNavigate } from "react-router-dom";

export const AppContext = createContext();
export const AppContextProvider = ({ children, user }) => {
  const baseUrl = import.meta.env.VITE_BASE_URL;

  return <AppContext.Provider value={{}}>{children}</AppContext.Provider>;
};
