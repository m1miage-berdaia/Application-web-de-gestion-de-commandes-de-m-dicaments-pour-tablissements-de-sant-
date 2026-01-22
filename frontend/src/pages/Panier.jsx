import { useState, useEffect } from "react";
import { Link } from "react-router-dom";
import { styles } from "../styles";
import { trash_icon } from "../assets";

const ConfirmDeleteModal = ({ item, onCancel, onConfirm }) => {
  if (!item) return null;

  return (
    <div className="fixed inset-0 bg-black/50 backdrop-blur-sm flex items-center justify-center z-50 p-4">
      <div className="bg-white rounded-3xl p-8 w-full max-w-md shadow-2xl max-h-[90vh] overflow-y-auto">
        <div className="flex items-start gap-3 mb-6">
          <div className="w-12 h-12 bg-red-100 rounded-2xl flex items-center justify-center flex-shrink-0 mt-0.5">
            <svg
              className="w-6 h-6 text-red-600"
              fill="none"
              stroke="currentColor"
              viewBox="0 0 24 24"
            >
              <path
                strokeLinecap="round"
                strokeLinejoin="round"
                strokeWidth={2}
                d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16"
              />
            </svg>
          </div>
          <div>
            <h2 className="text-lg font-bold text-gray-900">
              Confirmer suppression
            </h2>
            <p className="text-gray-600 text-sm">
              Cette action est irréversible
            </p>
          </div>
        </div>

        <p className="text-gray-700 mb-4 text-sm leading-relaxed">
          Voulez-vous vraiment supprimer{" "}
          <strong className="text-gray-900 font-semibold">
            "{item.reference.libelleReference}"
          </strong>{" "}
          du panier ?
        </p>

        <div className="flex gap-3 pt-4 border-t border-gray-200">
          <button
            onClick={onCancel}
            className="flex-1 px-6 py-3 text-sm rounded-2xl border-2 border-gray-200 text-gray-700 font-semibold hover:bg-gray-50 hover:border-gray-300 transition-all hover:cursor-pointer shadow-sm"
          >
            Annuler
          </button>
          <button
            onClick={onConfirm}
            className="flex-1 px-6 py-3 text-sm rounded-2xl bg-red-600 text-white font-semibold hover:bg-red-700 active:scale-[0.98] transition-all shadow-lg hover:cursor-pointer"
          >
            Supprimer
          </button>
        </div>
      </div>
    </div>
  );
};

const StockValidationModal = ({
  insufficientItems,
  onForceValidate,
  onValidateInStockOnly,
  onCancel,
  validating,
}) => {
  if (!insufficientItems || insufficientItems.length === 0) return null;

  return (
    <div className="fixed inset-0 bg-black/50 backdrop-blur-sm flex items-center justify-center z-50 p-4">
      <div className="bg-white rounded-3xl p-8 w-full max-w-2xl shadow-2xl max-h-[90vh] overflow-y-auto">
        <div className="flex items-start gap-3 mb-6">
          <div className="w-12 h-12 bg-yellow-100 rounded-2xl flex items-center justify-center flex-shrink-0 mt-0.5">
            <svg
              className="w-6 h-6 text-yellow-600"
              fill="none"
              stroke="currentColor"
              viewBox="0 0 24 24"
            >
              <path
                strokeLinecap="round"
                strokeLinejoin="round"
                strokeWidth={2}
                d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-3L13.732 4c-.77-1.333-2.694-1.333-3.464 0L3.34 16c-.77 1.333.192 3 1.732 3z"
              />
            </svg>
          </div>
          <div>
            <h2 className="text-lg font-bold text-gray-900">
              Problème de stock
            </h2>
            <p className="text-gray-600 text-sm">
              Certaines références n'ont pas assez de stock
            </p>
          </div>
        </div>

        <div className="mb-6 p-4 bg-yellow-50 border border-yellow-200 rounded-2xl">
          <p className="text-sm text-yellow-800 mb-4">
            Les articles suivants n'ont pas assez de stock physique :
          </p>
          <div className="space-y-3 max-h-48 overflow-y-auto">
            {insufficientItems.map((item) => (
              <div
                key={item.idLigneCommande}
                className="flex justify-between items-center p-3 bg-white rounded-xl border-l-4 border-yellow-400"
              >
                <div>
                  <p className="font-medium text-gray-900 text-sm max-w-sm leading-snug line-clamp-2">
                    {item.reference.libelleReference}
                  </p>
                  <p className="text-xs text-gray-500">
                    Demande: {item.quantite} | Stock:{" "}
                    {item.reference?.stockLogique || 0}
                  </p>
                </div>
                <span className="text-sm font-semibold text-yellow-800 bg-yellow-100 px-3 py-1 rounded-full">
                  Manque {item.quantite - (item.reference?.stockLogique || 0)}
                </span>
              </div>
            ))}
          </div>
        </div>

        <div className="flex flex-col sm:flex-row gap-3 pt-4 border-t border-gray-200">
          <button
            onClick={onCancel}
            disabled={validating}
            className="flex-1 px-6 py-3 text-sm rounded-2xl border-2 border-gray-200 text-gray-700 font-semibold hover:bg-gray-50 hover:border-gray-300 transition-all shadow-sm disabled:opacity-50 disabled:cursor-not-allowed"
          >
            Annuler
          </button>
          <button
            onClick={onValidateInStockOnly}
            disabled={validating}
            className="flex-1 px-6 py-3 text-sm rounded-2xl bg-blue-600 text-white font-semibold hover:bg-blue-700 active:scale-[0.98] transition-all shadow-lg disabled:opacity-50 disabled:cursor-not-allowed"
          >
            {validating ? "Validation..." : "Valider seulement les disponibles"}
          </button>
          <button
            onClick={onForceValidate}
            disabled={validating}
            className="flex-1 px-6 py-3 text-sm rounded-2xl bg-green-pigment text-white font-semibold hover:bg-shamrock-green active:scale-[0.98] transition-all shadow-lg disabled:opacity-50 disabled:cursor-not-allowed"
          >
            {validating ? "Validation..." : "Valider tout de même"}
          </button>
        </div>
      </div>
    </div>
  );
};

export default function Panier() {
  const [panier, setPanier] = useState(null);
  const [loading, setLoading] = useState(true);
  const [updating, setUpdating] = useState(false);
  const [itemToDelete, setItemToDelete] = useState(null);
  const [error, setError] = useState(null);
  const [editingQuantities, setEditingQuantities] = useState({});

  // États pour la validation panier
  const [showStockModal, setShowStockModal] = useState(false);
  const [insufficientItems, setInsufficientItems] = useState([]);
  const [validating, setValidating] = useState(false);

  const fetchPanier = async () => {
    setLoading(true);
    setError(null);
    try {
      const response = await fetch("/api/commandes/panier", {
        credentials: "include",
      });

      if (!response.ok) {
        if (response.status === 404) {
          setPanier({ lignes: [] });
        } else {
          throw new Error(`Erreur ${response.status}`);
        }
      } else {
        const data = await response.json();
        setPanier(data);
      }
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  };

  const updateQuantite = async (idLigneCommande, nouvelleQuantite) => {
    if (nouvelleQuantite < 1) return;

    setUpdating(true);
    try {
      const response = await fetch(`/api/lignes/${idLigneCommande}/quantite`, {
        method: "PUT",
        credentials: "include",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ quantite: nouvelleQuantite }),
      });

      if (!response.ok) throw new Error("Erreur mise à jour");

      await fetchPanier(); // Refresh complet
    } catch (err) {
      console.error("Erreur update:", err);
    } finally {
      setUpdating(false);
      setEditingQuantities((prev) => ({ ...prev, [idLigneCommande]: false }));
    }
  };

  const deleteItem = async (idLigneCommande) => {
    setUpdating(true);
    try {
      const response = await fetch(`/api/lignes/${idLigneCommande}`, {
        method: "DELETE",
        credentials: "include",
      });

      if (!response.ok) throw new Error("Erreur suppression");

      await fetchPanier();
    } catch (err) {
      console.error("Erreur delete:", err);
    } finally {
      setUpdating(false);
    }
  };

  const confirmDelete = () => {
    if (itemToDelete) {
      deleteItem(itemToDelete.idLigneCommande);
      setItemToDelete(null);
    }
  };

  const totalPanier =
    panier?.lignes?.reduce(
      (sum, ligne) => sum + ligne.prixDAchat * ligne.quantite,
      0,
    ) || 0;

  // Fonctions édition quantité
  const startEditing = (idLigneCommande) => {
    setEditingQuantities((prev) => ({ ...prev, [idLigneCommande]: true }));
  };

  const handleQuantityChange = (idLigneCommande, value) => {
    const numValue = parseInt(value) || 1;
    if (numValue >= 1) {
      updateQuantite(idLigneCommande, numValue);
    }
  };

  // Fonctions validation panier
  const validatePanier = async () => {
    setValidating(true);
    try {
      const response = await fetch("/api/commandes/panier/validate", {
        method: "POST",
        credentials: "include",
      });

      if (!response.ok) {
        const errorData = await response.json();
        throw new Error(errorData.message || "Erreur validation");
      }

      // Succès : rediriger vers la commande
      window.location.href = `/commandes/${panier.ncommande}`;
    } catch (err) {
      console.error("Erreur validation:", err);
      alert(`Erreur: ${err.message}`);
    } finally {
      setValidating(false);
      setShowStockModal(false);
    }
  };

  const checkStockAndValidate = async () => {
    try {
      // Identifier les refs insuffisantes
      console.log(panier.lignes);
      const insufficient = panier.lignes.filter(
        (ligne) => ligne.quantite > (ligne.reference?.stockLogique || 0),
      );

      if (insufficient.length === 0) {
        // Tout est OK, valider directement
        await validatePanier();
        return;
      }

      // Afficher le popup
      setInsufficientItems(insufficient);
      setShowStockModal(true);
    } catch (err) {
      console.error("Erreur vérification stock:", err);
    }
  };

  const handleForceValidate = async () => {
    await validatePanier();
  };

  const handleValidateInStockOnly = async () => {
    try {
      // Supprimer les refs insuffisantes
      const deletePromises = insufficientItems.map((item) =>
        fetch(`/api/lignes/${item.idLigneCommande}`, {
          method: "DELETE",
          credentials: "include",
        }),
      );

      await Promise.all(deletePromises);

      // Refresh panier
      await fetchPanier();

      // Valider le panier restant
      setTimeout(async () => {
        await validatePanier();
      }, 500);
    } catch (err) {
      console.error("Erreur validation partielle:", err);
      alert("Erreur lors de la validation partielle");
    }
  };

  const handleCancelValidation = () => {
    setShowStockModal(false);
    setInsufficientItems([]);
  };

  const renderCTA = () => (
    <button
      onClick={checkStockAndValidate}
      disabled={loading || updating || validating}
      className="block text-center px-8 py-3 bg-green-pigment text-white rounded-xl font-semibold text-sm shadow-lg hover:shadow-xl hover:bg-shamrock-green transition-all disabled:opacity-50 disabled:cursor-not-allowed"
    >
      {validating ? "Validation..." : "Valider la commande"}
    </button>
  );

  useEffect(() => {
    fetchPanier();
  }, []);

  if (error) {
    return (
      <div className={`min-h-screen ${styles.paddingY}`}>
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="bg-red-50 border border-red-200 rounded-3xl p-8 mb-12 shadow-xl max-w-2xl mx-auto">
            <div className="text-center">
              <div className="w-24 h-24 mx-auto mb-6 bg-red-100 rounded-2xl flex items-center justify-center">
                <svg
                  className="w-12 h-12 text-red-500"
                  fill="none"
                  stroke="currentColor"
                  viewBox="0 0 24 24"
                >
                  <path
                    strokeLinecap="round"
                    strokeLinejoin="round"
                    strokeWidth={1}
                    d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-3L13.732 4c-.77-1.333-2.694-1.333-3.464 0L3.34 16c-.77 1.333.192 3 1.732 3z"
                  />
                </svg>
              </div>
              <h2 className="text-2xl font-bold text-gray-900 mb-4">{error}</h2>
              <button
                onClick={fetchPanier}
                className="px-6 py-3 bg-green-pigment text-white rounded-xl font-semibold hover:shadow-xl transition-all"
              >
                Réessayer
              </button>
            </div>
          </div>
        </div>
      </div>
    );
  }

  return (
    <div className={`min-h-screen ${styles.paddingY}`}>
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        {/* Header */}
        <div className="mb-12">
          <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
            <div>
              <h1 className="text-3xl font-bold text-gray-900 mb-2">
                Mon panier
              </h1>
              <p className="text-gray-600 text-sm">
                {panier?.lignes?.length || 0} article
                {panier?.lignes?.length !== 1 ? "s" : ""}
              </p>
            </div>
            {panier?.nomType && (
              <span className="inline-flex px-4 py-2 rounded-full bg-gradient-to-r from-purple-500 to-pink-500 text-white font-semibold text-sm">
                {panier.nomType}
              </span>
            )}
          </div>
        </div>

        {loading ? (
          <div className="flex items-center justify-center py-32">
            <div className="flex flex-col items-center">
              <div className="animate-spin rounded-full h-16 w-16 border-b-2 border-green-pigment mb-6"></div>
              <p className="text-lg text-gray-600 font-medium">
                Chargement du panier...
              </p>
            </div>
          </div>
        ) : panier?.lignes?.length === 0 ? (
          <div className="text-center py-32 bg-gray-50 rounded-3xl border-2 border-dashed border-gray-200">
            <div className="w-17 h-17 mx-auto mb-6 bg-gray-200 rounded-2xl flex items-center justify-center">
              <svg
                className="w-12 h-12 text-gray-400"
                fill="none"
                stroke="currentColor"
                viewBox="0 0 24 24"
              >
                <path
                  strokeLinecap="round"
                  strokeLinejoin="round"
                  strokeWidth={1}
                  d="M20 13V6a2 2 0 00-2-2H6a2 2 0 00-2 2v7m16 0v5a2 2 0 01-2 2H6a2 2 0 01-2-2v-5m16 0h-2.586a1 1 0 00-.707.293l-2.414 2.414a1 1 0 01-.707.293h-3.172a1 1 0 01-.707-.293l-2.414-2.414A1 1 0 006.586 13H4"
                />
              </svg>
            </div>
            <h3 className="text-xl font-bold text-gray-900 mb-4">
              Panier vide
            </h3>
            <p className="text-sm text-gray-600 mb-8 max-w-md mx-auto">
              Ajoutez des médicaments depuis le catalogue pour commencer votre
              commande
            </p>
            <Link
              to="/catalogue"
              className="inline-flex items-center px-8 py-3 text-sm bg-green-pigment text-white rounded-2xl font-bold  shadow-xl hover:shadow-2xl transition-all hover:cursor-pointer"
            >
              Parcourir le catalogue
            </Link>
          </div>
        ) : (
          <>
            {/* Tableau lignes panier */}
            <div className="bg-white rounded-3xl shadow-xl overflow-hidden mb-12">
              <div className="overflow-x-auto">
                <table className="w-full">
                  <thead className="bg-gray-50">
                    <tr>
                      <th className="px-8 py-6 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                        Référence
                      </th>
                      <th className="px-6 py-6 text-center text-xs font-semibold text-gray-600 uppercase tracking-wider">
                        Prix unitaire
                      </th>
                      <th className="px-6 py-6 text-center text-xs font-semibold text-gray-600 uppercase tracking-wider">
                        Quantité
                      </th>
                      <th className="px-6 py-6 text-center text-xs font-semibold text-gray-600 uppercase tracking-wider">
                        Livrable
                      </th>
                      <th className="px-8 py-6 text-right text-xs font-semibold text-gray-600 uppercase tracking-wider">
                        Total
                      </th>
                      <th className="px-6 py-6 text-center text-xs font-semibold text-gray-600 uppercase tracking-wider">
                        Action
                      </th>
                    </tr>
                  </thead>
                  <tbody className="divide-y divide-gray-200">
                    {panier.lignes.map((ligne) => {
                      const totalLigne = ligne.prixDAchat * ligne.quantite;
                      const pourcentageLivrable = (
                        (ligne.livrable / ligne.quantite) *
                        100
                      ).toFixed(0);
                      const isEditing =
                        editingQuantities[ligne.idLigneCommande];

                      return (
                        <tr
                          key={ligne.idLigneCommande}
                          className="hover:bg-gray-50 transition-colors"
                        >
                          <td className="px-8 py-6 whitespace-nowrap">
                            <div className="text-sm font-medium text-gray-900 max-w-md line-clamp-1 overflow-hidden text-ellipsis">
                              {ligne.reference.libelleReference}
                            </div>
                          </td>
                          <td className="px-6 py-6 whitespace-nowrap text-center">
                            <span className="font-mono text-sm text-gray-900">
                              {ligne.prixDAchat.toFixed(2)} €
                            </span>
                          </td>
                          <td className="py-6 px-8 flex whitespace-nowrap text-center">
                            <div className="flex w-fit items-center bg-gray-100 rounded-full">
                              <button
                                onClick={() =>
                                  updateQuantite(
                                    ligne.idLigneCommande,
                                    ligne.quantite - 1,
                                  )
                                }
                                className="w-10 h-10 flex items-center justify-center rounded-full text-lg font-bold text-gray-600 hover:bg-gray-200 transition-all hover:cursor-pointer disabled:opacity-50 disabled:cursor-not-allowed"
                              >
                                −
                              </button>

                              {isEditing ? (
                                <input
                                  type="number"
                                  min="1"
                                  defaultValue={ligne.quantite}
                                  onBlur={(e) => {
                                    const newValue =
                                      parseInt(e.target.value) || 1;
                                    handleQuantityChange(
                                      ligne.idLigneCommande,
                                      newValue,
                                    );
                                  }}
                                  onKeyDown={(e) => {
                                    if (e.key === "Enter") {
                                      const newValue =
                                        parseInt(e.target.value) || 1;
                                      handleQuantityChange(
                                        ligne.idLigneCommande,
                                        newValue,
                                      );
                                    }
                                  }}
                                  autoFocus
                                  className="w-10 text-center font-semibold text-gray-800 text-sm bg-transparent border-0 focus:outline-none focus:ring-2 focus:ring-blue-500 rounded focus:bg-white"
                                />
                              ) : (
                                <button
                                  onClick={() =>
                                    startEditing(ligne.idLigneCommande)
                                  }
                                  className="w-10 text-center font-semibold text-gray-800 text-sm hover:bg-gray-200 px-2 py-2 transition-all hover:cursor-pointer"
                                >
                                  {ligne.quantite}
                                </button>
                              )}

                              <button
                                onClick={() =>
                                  updateQuantite(
                                    ligne.idLigneCommande,
                                    ligne.quantite + 1,
                                  )
                                }
                                className="w-10 h-10 flex items-center justify-center rounded-full text-lg font-bold text-gray-600 hover:bg-gray-200 transition-all hover:cursor-pointer disabled:opacity-50 disabled:cursor-not-allowed"
                              >
                                +
                              </button>
                            </div>
                          </td>
                          <td className="px-6 py-6 whitespace-nowrap text-center">
                            <span
                              className={`inline-flex px-3 py-1 rounded-full text-sm font-semibold ${
                                ligne.livrable === ligne.quantite
                                  ? "bg-green-100 text-green-800 border-green-200"
                                  : ligne.livrable > 0
                                    ? "bg-yellow-100 text-yellow-800 border-yellow-200"
                                    : "bg-red-100 text-red-800 border-red-200"
                              }`}
                            >
                              {ligne.livrable}/{ligne.quantite} (
                              {pourcentageLivrable}%)
                            </span>
                          </td>
                          <td className="px-8 py-6 whitespace-nowrap text-right">
                            <span className="text-sm font-semibold">
                              {totalLigne.toFixed(2)} €
                            </span>
                          </td>
                          <td className="px-6 py-6 whitespace-nowrap text-center">
                            <button
                              onClick={() => setItemToDelete(ligne)}
                              disabled={updating}
                              className="p-2 hover:bg-red-50 hover:text-red-600 disabled:opacity-50 hover:cursor-pointer transition-all rounded-2xl disabled:cursor-not-allowed"
                              title="Supprimer du panier"
                            >
                              <img
                                src={trash_icon}
                                className="w-4.5 mx-auto"
                                alt="Supprimer"
                              />
                            </button>
                          </td>
                        </tr>
                      );
                    })}
                  </tbody>
                </table>
              </div>

              {/* Total ligne */}
              {panier.lignes.length > 0 && (
                <div className="bg-gradient-to-r from-gray-50 to-gray-100 py-4 px-8 border-t border-gray-200">
                  <div className="flex justify-between items-center text-xl font-bold">
                    <span className="text-gray-900">Total panier :</span>
                    <span className="text-green-pigment">
                      {totalPanier.toFixed(2)} €
                    </span>
                  </div>
                </div>
              )}
            </div>

            {/* CTA fixe */}
            <div className="fixed bottom-6 left-1/2 -translate-x-1/2 bg-white/95 backdrop-blur-md shadow-2xl rounded-3xl px-8 py-6 border border-gray-200 w-full max-w-2xl z-40">
              <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4 text-center sm:text-left">
                <div className="text-lg font-bold text-gray-900">
                  Total:{" "}
                  <span className="text-green-pigment text-xl">
                    {totalPanier.toFixed(2)} €
                  </span>
                </div>
                {renderCTA()}
              </div>
            </div>
          </>
        )}

        <StockValidationModal
          insufficientItems={insufficientItems}
          onForceValidate={handleForceValidate}
          onValidateInStockOnly={handleValidateInStockOnly}
          onCancel={handleCancelValidation}
          validating={validating}
        />
        <ConfirmDeleteModal
          item={itemToDelete}
          onCancel={() => setItemToDelete(null)}
          onConfirm={confirmDelete}
        />
      </div>
    </div>
  );
}
