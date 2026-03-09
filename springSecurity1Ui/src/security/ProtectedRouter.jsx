import React from "react";
import { Navigate } from "react-router-dom";

const ProtectedRouter = ({ children }) => {
  const token = sessionStorage.getItem("authToken");
  if (!token) {
    return <Navigate to="/login" />;
  }

  return children;
};

export default ProtectedRouter;
