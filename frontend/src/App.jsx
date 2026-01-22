import { lazy, Suspense, useContext } from "react";
import { Routes, Route, Navigate, useLocation } from "react-router-dom";
import { Navbar } from "./components/Navbar";
import { AuthContext } from "./context/AuthContext.jsx";

const Home = lazy(() => import("./pages/Home"));
const Login = lazy(() => import("./pages/Login"));
const Catalogue = lazy(() => import("./pages/Catalogue"));
const Profile = lazy(() => import("./pages/Profile"));
const Etablissement = lazy(() => import("./pages/Etablissement"));
const Panier = lazy(() => import("./pages/Panier"));
const Contact = lazy(() => import("./pages/Contact"));
const Signup = lazy(() => import("./pages/SignUp"));
const Commandes = lazy(() => import("./pages/Commandes"));
const CommandeDetails = lazy(() => import("./pages/CommandeDetails"));
const ReferenceDetails = lazy(() => import("./pages/ReferenceDetails"));

function App() {
  const location = useLocation();

  const hideNavbarRoutes = ["/login", "/signup"];
  const { user, logout, loading, checkAuth, setUser } = useContext(AuthContext);

  const shouldShowNavbar = !hideNavbarRoutes.includes(location.pathname);
  return (
    <div>
      {shouldShowNavbar && !loading && (
        <Navbar user={user} logout={logout} loading={loading} />
      )}
      <Suspense fallback={<div>Loading...</div>}>
        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/catalogue" element={<Catalogue />} />
          <Route path="/reference/:id" element={<ReferenceDetails />} />
          <Route path="/login" element={<Login checkAuth={checkAuth} />} />
          <Route path="/signup" element={<Signup />} />
          <Route
            path="/profile"
            element={
              <Profile user={user} loading={loading} setUser={setUser} />
            }
          />
          <Route
            path="/etablissement"
            element={<Etablissement user={user} />}
          />
          <Route path="/panier" element={<Panier />} />
          <Route path="/contact" element={<Contact />} />
          <Route path="/commandes" element={<Commandes user={user} />} />
          <Route
            path="/commandes/:id"
            element={<CommandeDetails user={user} />}
          />
          <Route path="*" element={<Navigate to="/" />} />
        </Routes>
      </Suspense>
    </div>
  );
}

export default App;
