import { createContext, useCallback, useEffect, useState } from "react";
import {
  getRequest,
  postRequest,
  deleteRequest,
  putRequest,
} from "../utils/services";
import { useNavigate } from "react-router-dom";

export const AppContext = createContext();
export const ContextProvider = ({ children, user }) => {
  const baseUrl = import.meta.env.VITE_BASE_URL;

  return <QuoteContext.Provider value={{}}>{children}</QuoteContext.Provider>;
};
