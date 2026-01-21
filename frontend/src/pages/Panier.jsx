import { trash_icon } from "../assets";
import { styles } from "../styles";
import { useState } from "react";
import * as images from "../assets/index.js";

/* ===================== MODAL ===================== */
const ConfirmDeleteModal = ({ item, onCancel, onConfirm }) => {
  if (!item) return null;

  return (
    <div className="fixed inset-0 bg-black/50 flex items-center justify-center z-50">
      <div className="bg-white rounded-2xl p-6 w-full max-w-md shadow-xl">
        <h2 className="text-xl font-bold mb-3 text-gray-900">Confirmation</h2>

        <p className="mb-6 text-gray-600">
          Voulez-vous vraiment supprimer{" "}
          <strong className="text-gray-900">{item.libelle}</strong> du panier ?
        </p>

        <div className="flex justify-end gap-3">
          <button
            onClick={onCancel}
            className="px-5 py-2 rounded-full border text-gray-700
                       hover:bg-gray-200 hover:cursor-pointer transition font-medium"
          >
            Annuler
          </button>

          <button
            onClick={onConfirm}
            className="px-5 py-2 rounded-full hover:cursor-pointer font-medium bg-red-600 text-white
                       hover:bg-red-700 transition"
          >
            Supprimer
          </button>
        </div>
      </div>
    </div>
  );
};

/* ===================== PANIER ===================== */
const Panier = () => {
  const [cart, setCart] = useState([
    {
      id: 1,
      libelle: "Paracétamol 500mg",
      prixUnitaire: 2.5,
      quantite: 2,
      stock: "EN_STOCK",
    },
    {
      id: 2,
      libelle: "Ibuprofène 400mg",
      prixUnitaire: 3.2,
      quantite: 1,
      stock: "RUPTURE",
    },
  ]);

  const [itemToDelete, setItemToDelete] = useState(null);

  /* ===== Quantité ===== */
  const increment = (id) => {
    setCart((prev) =>
      prev.map((item) =>
        item.id === id ? { ...item, quantite: item.quantite + 1 } : item
      )
    );
  };

  const decrement = (id) => {
    setCart((prev) =>
      prev.map((item) =>
        item.id === id
          ? { ...item, quantite: Math.max(1, item.quantite - 1) }
          : item
      )
    );
  };

  const confirmDelete = () => {
    setCart((prev) => prev.filter((item) => item.id !== itemToDelete.id));
    setItemToDelete(null);
  };

  const totalPanier = cart.reduce(
    (sum, item) => sum + item.prixUnitaire * item.quantite,
    0
  );

  return (
    <div className={`min-h-screen max-w-7xl mx-auto ${styles.padding} pb-40`}>
      <h1 className="text-2xl font-bold mb-8 text-gray-900">Mon panier</h1>

      {/* ===================== TABLE ===================== */}
      <div className="bg-white shadow-lg rounded-2xl overflow-hidden">
        <table className="w-full text-sm">
          <thead className="bg-blue-50 text-gray-600">
            <tr>
              <th className="p-4 text-left">Référence</th>
              <th className="p-4">Prix unitaire</th>
              <th className="p-4">Quantité</th>
              <th className="p-4">Disponibilité</th>
              <th className="p-4 text-right">Total</th>
              <th className="p-4 text-center">Action</th>
            </tr>
          </thead>

          <tbody>
            {cart.map((item) => (
              <tr
                key={item.id}
                className="border-t hover:bg-gray-50 transition border-black/30"
              >
                <td className="p-4 font-medium text-gray-900">
                  {item.libelle}
                </td>

                <td className="p-4 text-center">
                  {item.prixUnitaire.toFixed(2)} €
                </td>

                {/* ===== Compteur ===== */}
                <td className="p-4">
                  <div className="flex justify-center">
                    <div className="flex items-center bg-gray-100 rounded-full ">
                      <button
                        onClick={() => decrement(item.id)}
                        className="w-8 h-8 flex items-center justify-center
                                   rounded-full text-lg font-bold text-gray-600
                                   hover:bg-gray-200 hover:cursor-pointer transition"
                      >
                        −
                      </button>

                      <span className="w-8 text-center font-semibold text-gray-800">
                        {item.quantite}
                      </span>

                      <button
                        onClick={() => increment(item.id)}
                        className="w-8 h-8 flex items-center justify-center
                                   rounded-full text-lg font-bold text-gray-600
                                   hover:bg-gray-200 transition hover:cursor-pointer"
                      >
                        +
                      </button>
                    </div>
                  </div>
                </td>

                {/* ===== Stock ===== */}
                <td className="p-4 text-center">
                  {item.stock === "EN_STOCK" ? (
                    <span className="text-green-600 font-semibold">
                      En stock
                    </span>
                  ) : (
                    <span className="text-red-600 font-semibold">Rupture</span>
                  )}
                </td>

                <td className="p-4 text-right font-semibold">
                  {(item.prixUnitaire * item.quantite).toFixed(2)} €
                </td>

                <td className="p-4 text-center">
                  <button
                    onClick={() => setItemToDelete(item)}
                    className="hover:cursor-pointer hover:bg-black/5 p-2 rounded-full transition"
                  >
                    <img src={images.trash_icon} className="w-4" />
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>

      {/* ===================== TOTAL FIXE ===================== */}
      <div className="fixed bottom-10 bg-white shadow rounded-2xl w-full max-w-sm">
        <div className="p-6">
          <div className="flex justify-between text-lg font-bold mb-4">
            <span>Total</span>
            <span>{totalPanier.toFixed(2)} €</span>
          </div>

          <button
            className="px-8 py-2 rounded-full bg-green-pigment text-white text-sm font-semibold hover:bg-shamrock-green active:scale-95 transition-all shadow-lg hover:cursor-pointer"
          >
            Valider la commande
          </button>
        </div>
      </div>

      <ConfirmDeleteModal
        item={itemToDelete}
        onCancel={() => setItemToDelete(null)}
        onConfirm={confirmDelete}
      />
    </div>
  );
};

export default Panier;
