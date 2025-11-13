import { lazy, Suspense } from "react";
import { Routes, Route, Navigate } from "react-router-dom";
import { Navbar } from "./components/Navbar";
import CommandeType from "./pages/CommandeType";
import CommandeTypeDetails from "./pages/CommandeTypeDetails";


const Home = lazy(() => import("./pages/Home"));
const Login = lazy(() => import("./pages/Login"));


function App() {
  return (
    <div>
      <Navbar />
      <Suspense fallback={<div>Loading...</div>}>
        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/login" element={<Login />} />
          <Route path="/commande-type" element={<CommandeType />} />
          <Route path="/commande-type/:id" element={<CommandeTypeDetails />} />
          <Route path="*" element={<Navigate to="/" />} />
         
        </Routes>
      </Suspense>
    </div>
  );
}

export default App;
