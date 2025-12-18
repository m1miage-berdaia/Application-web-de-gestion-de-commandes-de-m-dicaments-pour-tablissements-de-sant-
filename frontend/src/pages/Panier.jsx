import { styles } from "../styles";
import { useState } from "react";

const ConfirmDeleteModal = ({ item, onCancel, onConfirm }) => {
  if (!item) return null;

  return (
    <div className="fixed inset-0 bg-black/50 flex items-center justify-center z-50">
      <div className="bg-white rounded-xl p-6 w-full max-w-md shadow-lg">
        <h2 className="text-lg font-bold mb-4">Confirmation</h2>
        <p className="mb-6">
          Voulez-vous vraiment supprimer <strong>{item.libelle}</strong> du
          panier ?
        </p>
        <div className="flex justify-end gap-4">
          <button
            onClick={onCancel}
            className="px-4 py-2 rounded border hover:bg-black/10 transition-all font-medium hover:cursor-pointer"
          >
            Annuler
          </button>
          <button
            onClick={onConfirm}
            className="px-4 py-2 rounded font-medium bg-red-600 text-white hover:bg-red-700 hover:cursor-pointer transition-all"
          >
            Supprimer
          </button>
        </div>
      </div>
    </div>
  );
};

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

  const updateQuantite = (id, quantite) => {
    setCart((prev) =>
      prev.map((item) =>
        item.id === id ? { ...item, quantite: Math.max(1, quantite) } : item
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
      <h1 className="text-2xl font-bold mb-6">Mon panier</h1>

      <div className="bg-white shadow rounded-xl overflow-hidden">
        <table className="w-full text-sm">
          <thead className="bg-gray-100">
            <tr className="text-left">
              <th className="p-3">Référence</th>
              <th className="p-3">Prix unitaire</th>
              <th className="p-3">Quantité</th>
              <th className="p-3">Disponibilité</th>
              <th className="p-3 text-right">Total</th>
              <th className="p-3 text-center">Action</th>
            </tr>
          </thead>
          <tbody>
            {cart.map((item) => (
              <tr key={item.id} className="border-b border-black/20">
                <td className="p-3 font-medium">{item.libelle}</td>
                <td className="p-3">{item.prixUnitaire.toFixed(2)} €</td>
                <td className="p-3">
                  <input
                    type="number"
                    min="1"
                    disabled={item.stock === "RUPTURE"}
                    value={item.quantite}
                    onChange={(e) =>
                      updateQuantite(item.id, Number(e.target.value))
                    }
                    className="w-16 border rounded px-2 py-1"
                  />
                </td>
                <td className="p-3">
                  {item.stock === "EN_STOCK" ? (
                    <span className="text-green-600 font-semibold">
                      En stock
                    </span>
                  ) : (
                    <span className="text-red-600 font-semibold">Rupture</span>
                  )}
                </td>
                <td className="p-3 text-right font-semibold">
                  {(item.prixUnitaire * item.quantite).toFixed(2)} €
                </td>
                <td className="p-3 text-center">
                  <button
                    onClick={() => setItemToDelete(item)}
                    className="text-red-600 hover:text-red-800 hover:cursor-pointer"
                  >
                    <svg
                      xmlns="http://www.w3.org/2000/svg"
                      className="h-5 w-5"
                      fill="none"
                      viewBox="0 0 24 24"
                      stroke="currentColor"
                      strokeWidth={2}
                    >
                      <path
                        strokeLinecap="round"
                        strokeLinejoin="round"
                        d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6M9 7h6m2 0H7m2-3h6a1 1 0 011 1v1H8V5a1 1 0 011-1z"
                      />
                    </svg>
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>

      <div className="fixed bottom-6 right-6 bg-white shadow-xl rounded-xl w-full max-w-sm">
        <div className="p-6">
          <div className="flex justify-between text-lg font-semibold mb-4">
            <span>Total panier</span>
            <span>{totalPanier.toFixed(2)} €</span>
          </div>
          <button className="w-full bg-blue-jeans hover:bg-cerulean-crayola text-white py-3 rounded-lg font-medium hover:shadow-lg transition-all hover: cursor-pointer">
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
