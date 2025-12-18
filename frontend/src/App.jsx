import { lazy, Suspense } from "react";
import { Routes, Route, Navigate, useLocation } from "react-router-dom";
import { Navbar } from "./components/Navbar";
import CommandeType from "./pages/CommandeType";
import CommandeTypeDetails from "./pages/CommandeTypeDetails";
import ReferenceDetails from "./pages/ReferenceDetails.jsx";

const Home = lazy(() => import("./pages/Home"));
const Login = lazy(() => import("./pages/Login"));
const Catalogue = lazy(() => import("./pages/Catalogue"));
const Profile = lazy(() => import("./pages/Profile"));
const Etablissement = lazy(() => import("./pages/Etablissement"));
const Panier = lazy(() => import("./pages/Panier"));
const Contact = lazy(() => import("./pages/Contact"));
const Signup = lazy(() => import("./pages/SignUp"));

function App() {
  const location = useLocation();

  const hideNavbarRoutes = ["/login", "/signup"];

  const shouldShowNavbar = !hideNavbarRoutes.includes(location.pathname);
  return (
    <div>
      {shouldShowNavbar && <Navbar />}
      <Suspense fallback={<div>Loading...</div>}>
        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/catalogue" element={<Catalogue />} />
          <Route path="/catalogue/reference/:id" element={<ReferenceDetails />} />
          <Route path="/login" element={<Login />} />
          <Route path="/signup" element={<Signup />} />
          <Route path="/profile" element={<Profile />} />
          <Route path="/etablissement" element={<Etablissement />} />
          <Route path="/panier" element={<Panier />} />
          <Route path="/contact" element={<Contact />} />
          <Route path="/commande-type" element={<CommandeType />} />
          <Route path="/commande-type/:id" element={<CommandeTypeDetails />} />
          <Route path="*" element={<Navigate to="/" />} />
        </Routes>
      </Suspense>
    </div>
  );
}

export default App;
