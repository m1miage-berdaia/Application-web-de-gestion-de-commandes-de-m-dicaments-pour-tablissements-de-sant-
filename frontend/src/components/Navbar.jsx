import { styles } from "../styles";
import * as images from "../assets";
import { useState, useContext } from "react";
import { Link } from "react-router-dom";
import { AuthContext } from "../context/AuthContext";

export const Navbar = ({ user, logout }) => {
  const [showMenu, setShowMenu] = useState(false);

  return (
    <nav
      className={`border-b border-black/20 backdrop-blur ${styles.paddingX} w-full flex items-center justify-between py-1 fixed top-0 z-20`}
    >
      <Link to="/">
        <img
          src={images.logo}
          alt="Logo"
          className="h-[50px] hover:cursor-pointer"
        />
      </Link>
      {user ? (
        <>
          <div className="hidden md:flex">
            {" "}
            {/* Responsive */}
            <ul className="list-none flex flex-row items-center justify-end flex-1 gap-4 font-normal text-[15px]">
              <li>
                <Link
                  to="/catalogue"
                  className="font-medium flex flex-row gap-2 items-center py-2 px-4 hover:bg-black/10 rounded-md transition-all"
                >
                  <img src={images.bag_icon} alt="catalogue" className="w-5" />
                  <span>Catalogue</span>
                </Link>
              </li>
              <li>
                <Link
                  to="/panier"
                  className="font-medium flex flex-row gap-2 items-center py-2 px-4 hover:bg-black/10 rounded-md transition-all"
                >
                  <img src={images.cart_icon} alt="panier" className="w-5" />
                  <span>Panier</span>
                </Link>
              </li>
              <li>
                <Link
                  to="/contact"
                  className="font-medium flex flex-row gap-2 items-center py-2 px-4 hover:bg-black/10 rounded-md transition-all"
                >
                  <img
                    src={images.contact_icon}
                    alt="contact"
                    className="w-5"
                  />
                  <span>Contact</span>
                </Link>
              </li>
            </ul>
          </div>

          {/* Menu utilisateur */}
          <div
            className="relative flex flex-row items-center gap-3 hover:cursor-pointer p-2 rounded-md hover:bg-black/10 transition-all"
            onClick={() => setShowMenu(!showMenu)}
          >
            <span className="text-[15px] font-medium hidden sm:block">
              {user.prenom} {user.nom}
            </span>

            <img
              src={showMenu ? images.close_icon : images.arrow}
              alt="menu"
              className={`w-4 transition-transform ${showMenu ? "rotate-180" : ""}`}
            />
          </div>

          {showMenu && (
            <div className="absolute top-16 right-1 w-56 text-sm bg-white border-2 border-black/10 rounded-xl shadow-2xl flex flex-col z-30">
              <Link
                to="/profile"
                className="px-6 py-3 hover:bg-black/5 transition-all font-medium border-b border-black/5"
                onClick={() => setShowMenu(false)}
              >
                Mon Profile
              </Link>
              <Link
                to="/commandes"
                className="px-6 py-3 hover:bg-black/5 transition-all font-medium border-b border-black/5"
                onClick={() => setShowMenu(false)}
              >
                Mes Commandes
              </Link>
              <Link
                to="/etablissement"
                className="px-6 py-3 hover:bg-black/5 transition-all font-medium border-b border-black/5"
                onClick={() => setShowMenu(false)}
              >
                Mon Établissement
              </Link>
              <button
                onClick={() => {
                  logout();
                  setShowMenu(false);
                }}
                className="px-6 py-3 hover:bg-red-50 text-red-600 hover:text-red-700 transition-all font-medium hover:cursor-pointer "
              >
                Se Déconnecter
              </button>
            </div>
          )}
        </>
      ) : (
        <Link
          to="/login"
          className="w-[150px] text-[15px] font-semibold bg-sheen-green text-white py-2 px-6 rounded-full hover:bg-dark-pastel-green hover:shadow-md transition-all text-center"
        >
          Se connecter
        </Link>
      )}
    </nav>
  );
};
