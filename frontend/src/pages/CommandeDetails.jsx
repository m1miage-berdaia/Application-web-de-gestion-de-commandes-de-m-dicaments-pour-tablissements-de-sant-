import { styles } from "../styles";
import { useState, useEffect } from "react";
import { useParams, Link, useNavigate } from "react-router-dom";

const ETAT_BADGES = {
  PANIER: "bg-yellow-100 text-yellow-800 border-yellow-200",
  EN_COURS: "bg-blue-100 text-blue-800 border-blue-200",
  VALIDEE: "bg-green-100 text-green-800 border-green-200",
  LIVREE: "bg-indigo-100 text-indigo-800 border-indigo-200",
  ANNULEE: "bg-red-100 text-red-800 border-red-200",
};

export default function CommandeDetails() {
  const { id } = useParams();
  const navigate = useNavigate();
  const [commande, setCommande] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [updating, setUpdating] = useState(false);

  useEffect(() => {
    fetchCommande();
  }, [id]);

  const fetchCommande = async () => {
    setLoading(true);
    setError("");
    try {
      const response = await fetch(`/api/commandes/${id}`, {
        credentials: "include",
      });

      if (!response.ok) {
        throw new Error(`Erreur ${response.status}`);
      }

      const data = await response.json();
      setCommande(data);
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  };

  const handleAddToPanier = async () => {
    if (!commande.nomType || commande.etat !== "EN_COURS") return;

    setUpdating(true);
    try {
      const response = await fetch(`/api/commandes/${id}/panier`, {
        method: "POST",
        credentials: "include",
        headers: { "Content-Type": "application/json" },
      });

      if (!response.ok) throw new Error("Erreur ajout panier");

      await fetchCommande();
    } catch (err) {
      console.error("Panier error:", err);
    } finally {
      setUpdating(false);
    }
  };

  if (loading) {
    return (
      <div className={`min-h-screen ${styles.paddingY}`}>
        <div className="flex items-center justify-center py-20">
          <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-green-pigment"></div>
        </div>
      </div>
    );
  }

  if (error || !commande) {
    return (
      <div className={`min-h-screen ${styles.paddingY}`}>
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="bg-red-50 border border-red-200 rounded-2xl p-6 mb-8">
            <p className="text-red-800 font-medium">{error || "Commande introuvable"}</p>
            <button
              onClick={() => fetchCommande()}
              className="mt-2 text-green-pigment hover:underline"
            >
              Réessayer
            </button>
          </div>
          <Link
            to="/commandes"
            className="inline-flex items-center px-6 py-3 bg-green-pigment text-white rounded-xl font-semibold hover:shadow-xl transition-all"
          >
            ← Retour commandes
          </Link>
        </div>
      </div>
    );
  }

  const isTypeCommande = !!commande.nomType;

  return (
    <div className={`min-h-screen ${styles.paddingY}`}>
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        {/* Header */}
        <div className="mb-8">
          <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
            <div>
              <Link
                to="/commandes"
                className="inline-flex items-center text-green-pigment hover:text-green-700 font-semibold mb-2"
              >
                <svg className="w-5 h-5 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M15 19l-7-7 7-7" />
                </svg>
                Retour commandes
              </Link>
              <h1 className="text-2xl font-bold text-gray-900">
                Commande #{commande.ncommande}
              </h1>
              <p className="text-gray-600">{commande.description}</p>
            </div>
                {isTypeCommande && (
                  <button
                    onClick={handleAddToPanier}
                    className="px-6 py-2 bg-green-pigment rounded-full text-white font-semibold text-sm shadow-lg hover:shadow-xl hover:bg-shamrock-green transition-all disabled:opacity-70 hover:cursor-pointer"
                  >
                 Ajouter au panier
                  </button>
                )}
          </div>
        </div>

        {/* Infos principales */}
        <div className="bg-white rounded-3xl shadow-xl overflow-hidden mb-8">
          <div className="px-6 border-b border-gray-200">
            <div className="flex flex-col lg:flex-row lg:items-start lg:gap-8">
              <div className="flex-1">
                <div className="grid grid-cols-1 md:grid-cols-2 gap-6 mb-6">
                  <div className="bg-gray-50 rounded-2xl p-6">
                    <p className="text-sm font-medium text-gray-600 mb-2">Date</p>
                    <p className="font-semibold text-sm">
                      {new Date(commande.dateCommande).toLocaleDateString("fr-FR", {
                        weekday: "long",
                        year: "numeric",
                        month: "long",
                        day: "numeric",
                      })}
                    </p>
                  </div>
                  <div className="bg-linear-to-r from-blue-50 to-indigo-50 rounded-2xl p-6">
                    <p className="text-sm font-medium text-gray-600 mb-2">Type</p>
                    {isTypeCommande ? (
                      <span className="font-semibold text-sm">
                        {commande.nomType}
                      </span>
                    ) : (
                      <span className="font-semibold text-sm">Standard</span>
                    )}
                  </div>
                </div>
              </div>

              <div className="w-full lg:w-80 space-y-4 mt-6 lg:mt-0">
                <span
                  className={`flex justify-center py-2 rounded-full text-sm font-semibold border w-full text-center ${
                    ETAT_BADGES[commande.etat] || "bg-gray-100 text-gray-800 border-gray-200"
                  }`}
                >
                  {commande.etat.replace("_", " ").toLowerCase()}
                </span>

                <Link
                  to={`/commande-type/${commande.ncommande}/pdf`}
                  className="w-full block text-center px-6 py-3 bg-green-pigment text-white rounded-xl font-semibold text-sm shadow-lg hover:shadow-xl hover:bg-shamrock-green transition-all"
                >
                  Télécharger PDF
                </Link>
              </div>
            </div>
          </div>
        </div>

        {/* Lignes commande */}
        {commande.lignes && commande.lignes.length > 0 ? (
          <div className="bg-white rounded-3xl shadow-xl overflow-hidden">
            <div className="p-8 border-b border-gray-200">
              <h2 className="text-lg font-bold text-gray-900 flex items-center gap-3">
                Détails de la commande
              </h2>
            </div>

            <div className="overflow-x-auto">
              <table className="w-full">
                <thead className="bg-gray-50">
                  <tr>
                    <th className="px-6 py-4 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                      Référence
                    </th>
                    <th className="px-6 py-4 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                      Description
                    </th>
                    <th className="px-6 py-4 text-right text-xs font-semibold text-gray-600 uppercase tracking-wider">
                      Qté
                    </th>
                    <th className="px-6 py-4 text-right text-xs font-semibold text-gray-600 uppercase tracking-wider">
                      Prix unitaire
                    </th>
                    <th className="px-6 py-4 text-right text-xs font-semibold text-gray-600 uppercase tracking-wider">
                      Total
                    </th>
                    <th className="px-6 py-4 text-right text-xs font-semibold text-gray-600 uppercase tracking-wider">
                      Livrable
                    </th>
                  </tr>
                </thead>
                <tbody className="divide-y divide-gray-200">
                  {commande.lignes.map((ligne) => {
                    const total = ligne.quantite * ligne.prixDAchat;
                    return (
                      <tr key={ligne.idLigneCommande} className="hover:bg-gray-50 transition-colors">
                        <td className="px-6 py-4 whitespace-nowrap">
                          <div className="font-mono text-sm font-semibold text-gray-900">{ligne.reference.cip}</div>
                        </td>
                        <td className="px-6 py-4">
                          <div className="text-sm font-medium text-gray-900">{ligne.reference.libelleReference}</div>
                        </td>
                        <td className="px-6 py-4 whitespace-nowrap text-right">
                          <span className="font-semibold text-sm text-gray-900">{ligne.quantite}</span>
                        </td>
                        <td className="px-6 py-4 whitespace-nowrap text-right">
                          <span className="text-sm font-mono text-gray-700">{ligne.prixDAchat.toFixed(2)} €</span>
                        </td>
                        <td className="px-6 py-4 whitespace-nowrap text-right">
                          <span className="font-bold text-sm text-gray-900">{total.toFixed(2)} €</span>
                        </td>
                        <td className="px-6 py-4 whitespace-nowrap text-right">
                          <span
                            className={`px-3 py-1 rounded-full text-xs font-semibold ${
                              ligne.livrable > 0 ? "bg-green-100 text-green-800" : "bg-gray-100 text-gray-800"
                            }`}
                          >
                            {ligne.livrable}/{ligne.quantite}
                          </span>
                        </td>
                      </tr>
                    );
                  })}
                </tbody>
              </table>
            </div>

            {/* Total général */}
            <div className="bg-gray-50 p-6 border-t border-gray-200">
              <div className="flex justify-between items-center">
                <span className="text-lg font-bold text-gray-900">Total :</span>
                <span className="text-lg font-bold text-green-pigment">
                  {commande.lignes
                    .reduce((sum, ligne) => sum + ligne.quantite * ligne.prixDAchat, 0)
                    .toFixed(2)}{" "}
                  €
                </span>
              </div>
            </div>
          </div>
        ) : (
          <div className="text-center py-20 bg-gray-50 rounded-2xl">
            <div className="w-24 h-24 mx-auto mb-6 bg-gray-200 rounded-full flex items-center justify-center">
              <svg className="w-12 h-12 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path
                  strokeLinecap="round"
                  strokeLinejoin="round"
                  strokeWidth={1}
                  d="M9 12l2 2 4-4M7.835 4.697a3.42 3.42 0 001.946-.806 3.42 3.42 0 014.438 0 3.42 3.42 0 001.946.806 3.42 3.42 0 013.138 3.138 3.42 3.42 0 00.806 1.946 3.42 3.42 0 010 4.438 3.42 3.42 0 00-.806 1.946 3.42 3.42 0 01-3.138 3.138 3.42 3.42 0 00-1.946.806 3.42 3.42 0 01-4.438 0 3.42 3.42 0 00-1.946-.806 3.42 3.42 0 01-3.138-3.138 3.42 3.42 0 00-.806-1.946 3.42 3.42 0 010-4.438 3.42 3.42 0 00.806-1.946 3.42 3.42 0 013.138-3.138z"
                />
              </svg>
            </div>
            <h3 className="text-xl font-semibold text-gray-900 mb-2">Aucune ligne</h3>
            <p className="text-gray-600 mb-6">Cette commande ne contient aucune référence pour le moment.</p>
          </div>
        )}
      </div>
    </div>
  );
}
