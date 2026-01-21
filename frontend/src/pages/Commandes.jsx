import { styles } from "../styles";
import { useState, useEffect } from "react";
import { Link } from "react-router-dom";

const ETAT_BADGES = {
  PANIER: "bg-yellow-100 text-yellow-800 border-yellow-200",
  EN_COURS: "bg-blue-100 text-blue-800 border-blue-200",
  VALIDEE: "bg-green-100 text-green-800 border-green-200",
  LIVREE: "bg-indigo-100 text-indigo-800 border-indigo-200",
  ANNULEE: "bg-red-100 text-red-800 border-red-200",
};

export default function MesCommandes({ user }) {
  const [commandes, setCommandes] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");
  const [showTypesOnly, setShowTypesOnly] = useState(false);
  const [currentPage, setCurrentPage] = useState(0);
  const [totalPages, setTotalPages] = useState(0);
  const ITEMS_PER_PAGE = 10;

  const fetchCommandes = async (page = 0) => {
    setLoading(true);
    setError("");

    try {
      const params = new URLSearchParams({
        page: page.toString(),
        size: ITEMS_PER_PAGE.toString(),
        ...(showTypesOnly && { typeOnly: "true" }),
      });

      const response = await fetch(`/api/commandes?${params}`, {
        credentials: "include",
      });

      if (!response.ok) {
        throw new Error(`Erreur ${response.status}`);
      }

      const data = await response.json();
      setCommandes(data.content || []);
      setCurrentPage(data.pageNumber || 0);
      setTotalPages(data.totalPages || 0);
    } catch (err) {
      setError(err.message);
      setCommandes([]);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    if (user) {
      fetchCommandes(0);
    }
  }, [user, showTypesOnly]);

  return (
    <div className={`min-h-screen ${styles.paddingY}`}>
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        {/* Header */}
        <div className="mb-8">
          <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
            <div>
              <h1 className="text-2xl font-bold text-gray-900 mb-2">
                Mes commandes
              </h1>
              <p className="text-gray-600">
                {commandes.length} commande{commandes.length !== 1 ? "s" : ""}{" "}
                trouvée{showTypesOnly ? " (types uniquement)" : ""}
              </p>
            </div>

            <div className="flex gap-3">
              <button
                onClick={() => setShowTypesOnly(!showTypesOnly)}
                className={`px-6 py-2 rounded-xl font-semibold text-sm transition-all shadow-md hover:cursor-pointer ${
                  showTypesOnly
                    ? "bg-green-pigment text-white shadow-green-300 hover:shadow-green-400"
                    : "bg-white text-green-pigment border-2 border-green-200 hover:bg-green-50"
                }`}
              >
                {showTypesOnly ? "Toutes" : "Types uniquement"}
              </button>
              <Link
                to="/catalogue"
                className="px-6 py-2 bg-green-pigment text-white rounded-xl font-semibold text-sm shadow-lg hover:shadow-xl hover:bg-shamrock-green transition-all hover:cursor-pointer"
              >
                + Nouvelle commande
              </Link>
            </div>
          </div>
        </div>

        {error ? (
          <div className="bg-red-50 border border-red-200 rounded-2xl p-6 mb-8">
            <p className="text-red-800 font-medium">{error}</p>
            <button
              onClick={() => fetchCommandes(currentPage)}
              className="mt-2 text-green-pigment hover:underline"
            >
              Réessayer
            </button>
          </div>
        ) : loading ? (
          <div className="flex items-center justify-center py-20">
            <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-green-pigment"></div>
          </div>
        ) : commandes.length === 0 ? (
          <div className="text-center py-20 bg-gray-50 rounded-2xl">
            <div className="w-24 h-24 mx-auto mb-6 bg-gray-200 rounded-full flex items-center justify-center">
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
                  d="M20 7l-8-4-8 4m16 0l-8 4m8-4v10l-8 4m0-4V7m8 10v3m0 0l-8 4m8-4l-8-4"
                />
              </svg>
            </div>
            <h3 className="text-xl font-semibold text-gray-900 mb-2">
              Aucune commande
            </h3>
            <p className="text-gray-600 mb-6">
              Commencez par passer votre première commande
            </p>
            <Link
              to="/catalogue"
              className="inline-flex items-center px-6 py-3 bg-green-pigment text-white rounded-xl font-semibold hover:shadow-xl transition-all"
            >
              Passer commande
            </Link>
          </div>
        ) : (
          <>
            {/* Liste commandes */}
            <div className="bg-white rounded-3xl shadow-xl overflow-hidden">
              <div className="overflow-x-auto">
                <table className="w-full">
                  <thead className="bg-gray-50">
                    <tr>
                      <th className="px-6 py-4 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                        Numéro
                      </th>
                      <th className="px-6 py-4 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                        Description
                      </th>
                      <th className="px-6 py-4 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                        Type
                      </th>
                      <th className="px-6 py-4 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                        Date
                      </th>
                      <th className="px-6 py-4 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                        État
                      </th>
                      <th className="px-6 py-4 text-right text-xs font-semibold text-gray-600 uppercase tracking-wider">
                        Actions
                      </th>
                    </tr>
                  </thead>
                  <tbody className="divide-y divide-gray-200">
                    {commandes.map((commande) => (
                      <tr
                        key={commande.ncommande}
                        className="hover:bg-gray-50 transition-colors"
                      >
                        <td className="px-6 py-4 whitespace-nowrap font-mono text-sm font-semibold text-gray-900">
                          #{commande.ncommande}
                        </td>
                        <td className="px-6 py-4">
                          <div>
                            <p className="text-sm font-medium text-gray-900">
                              {commande.description}
                            </p>
                          </div>
                        </td>
                        <td className="px-6 py-4 whitespace-nowrap">
                          {commande.nomType ? (
                            <span className="inline-flex px-3 py-1 rounded-full text-xs font-semibold border bg-gray-100 text-gray-800 border-gray-200">
                              {commande.nomType}
                            </span>
                          ) : (
                            <span className="text-xs text-gray-500 font-medium">
                              Standard
                            </span>
                          )}
                        </td>
                        <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-900">
                          {new Date(commande.dateCommande).toLocaleDateString(
                            "fr-FR",
                            {
                              weekday: "short",
                              year: "numeric",
                              month: "short",
                              day: "numeric",
                            },
                          )}
                        </td>
                        <td className="px-6 py-4 whitespace-nowrap">
                          <span
                            className={`inline-flex px-3 py-1 rounded-full text-xs font-semibold border ${
                              ETAT_BADGES[commande.etat] ||
                              "bg-gray-100 text-gray-800 border-gray-200"
                            }`}
                          >
                            {commande.etat.replace("_", " ").toLowerCase()}
                          </span>
                        </td>
                        <td className="px-6 py-4 whitespace-nowrap text-right text-sm font-medium">
                          <Link
                            to={`/commandes/${commande.ncommande}`}
                            className="text-green-pigment hover:text-green-700 font-semibold hover:underline transition-colors"
                          >
                            Détails
                          </Link>
                        </td>
                      </tr>
                    ))}
                  </tbody>
                </table>
              </div>
            </div>

            {/* Pagination */}
            {totalPages > 1 && (
              <div className="flex items-center justify-between mt-8 px-4 sm:px-6 lg:px-8">
                <div className="flex gap-2">
                  <button
                    onClick={() => fetchCommandes(currentPage - 1)}
                    disabled={currentPage === 0}
                    className="px-4 py-2 border border-gray-300 rounded-lg disabled:opacity-50 hover:bg-gray-50 transition-all"
                  >
                    Précédent
                  </button>
                  <span className="px-4 py-2 text-sm text-gray-700">
                    Page {currentPage + 1} sur {totalPages}
                  </span>
                  <button
                    onClick={() => fetchCommandes(currentPage + 1)}
                    disabled={currentPage === totalPages - 1}
                    className="px-4 py-2 border border-gray-300 rounded-lg disabled:opacity-50 hover:bg-gray-50 transition-all"
                  >
                    Suivant
                  </button>
                </div>
              </div>
            )}
          </>
        )}
      </div>
    </div>
  );
}
