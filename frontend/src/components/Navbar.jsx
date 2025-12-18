import { styles } from "../styles";
import * as images from "../assets";
import { useState } from "react";

export const Navbar = () => {
  const user = true;
  const [showMenu, setShowMenu] = useState(false);
  return (
    <nav
      className={`border-b border-black/20 backdrop-blur ${styles.paddingX} w-full flex items-center justify-between py-1 fixed top-0 z-20`}
    >
      <img
        src={images.logo}
        alt="Logo"
        className="h-[50px] hover:cursor-pointer"
        onClick={() => (window.location.href = "/")}
      />
      {user ? (
        <>
          <div>
            <ul className="list-none flex flex-row items-center justify-end flex-1 gap-12 font-normal text-[15px]">
              <li>
                <a
                  className="font-medium flex fex-row gap-2 items-end justify-center py-2 px-6 hover:cursor-pointer hover:bg-black/10 rounded-md transition-all"
                  href="/catalogue"
                >
                  <img
                    src={images.bag_icon}
                    alt="home_icon"
                    className="w-[25px]"
                  />
                  <p>Catalogue</p>
                </a>
              </li>
              <li>
                <a
                  className="font-medium flex fex-row gap-2 items-end justify-center py-2 px-6 hover:cursor-pointer hover:bg-black/10 rounded-md transition-all"
                  href="/panier"
                >
                  <img
                    src={images.cart_icon}
                    alt="home_icon"
                    className="w-[25px]"
                  />
                  <p>Panier</p>
                </a>
              </li>
              <li>
                <a
                  className="font-medium flex fex-row gap-2 items-end justify-center py-2 px-6 hover:cursor-pointer hover:bg-black/10 rounded-md transition-all"
                  href="/contact"
                >
                  <img
                    src={images.contact_icon}
                    alt="home_icon"
                    className="w-[25px]"
                  />
                  <p>Contact</p>
                </a>
              </li>
            </ul>
          </div>
          <div
            className="relative flex flex-row items-end justify-center gap-2 hover:cursor-pointer"
            onClick={() => setShowMenu(!showMenu)}
          >
            <p className="text-[15px] font-medium">Utilisateur</p>
            <div className="w-5 h-[25px] flex items-center justify-center">
              <img
                src={`${showMenu ? images.close_icon : images.arrow}`}
                alt="icon"
                className={`${showMenu ? "w-full" : "w-[15px]"}`}
              />
            </div>
          </div>
          {showMenu ? (
            <div className="text-[15px] rounded-md absolute top-16 w-[200px] right-4 border-2 border-black/10 bg-white flex flex-col items-start justify-center">
              <a
                href="/profile"
                className="w-full px-4 py-2 hover:bg-black/10 transition-all font-medium "
              >
                Mon Profil
              </a>
              <a
                href="/commandes"
                className="w-full px-4 py-2 hover:bg-black/10 transition-all font-medium "
              >
                Mes Commandes
              </a>
              <a
                href="/etablissement"
                className="w-full px-4 py-2 hover:bg-black/10 transition-all font-medium"
              >
                Mon Établissement
              </a>
              <a
                href="/logout"
                className="w-full px-4 py-2 hover:bg-black/10 transition-all font-medium"
              >
                Se Déconnecter
              </a>
            </div>
          ) : null}
        </>
      ) : (
        <button
          className="w-[150px] text-[15px] font-semibold bg-sheen-green py-2 rounded-full hover:cursor-pointer hover:bg-dark-pastel-green transition-all"
          onClick={() => (window.location.href = "/login")}
        >
          Se connecter
        </button>
      )}
    </nav>
  );
};
