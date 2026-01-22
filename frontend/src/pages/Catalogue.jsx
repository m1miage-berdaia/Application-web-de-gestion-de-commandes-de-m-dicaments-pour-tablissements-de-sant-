import { useEffect, useState, useCallback } from "react";
import { Link } from "react-router-dom";
import { Reference } from "../components/Reference";
import { styles } from "../styles.js";

const ITEMS_PER_PAGE = 15;

export default function Catalogue() {
  const [references, setReferences] = useState([]);
  const [currentPage, setCurrentPage] = useState(0);
  const [totalPages, setTotalPages] = useState(0);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);
  const [searchTerm, setSearchTerm] = useState("");
  const [onlyGenerique, setOnlyGenerique] = useState(false);
  const [debounceTimer, setDebounceTimer] = useState(null);

  // Reset page à 0 quand on change les filtres
  useEffect(() => {
    setCurrentPage(0);
  }, [searchTerm, onlyGenerique]);

  const fetchReferences = useCallback(
    async (page = 0, forceRefresh = false) => {
      setLoading(true);
      setError(null);

      try {
        const params = new URLSearchParams({
          page: page.toString(),
          size: ITEMS_PER_PAGE.toString(),
          ...(searchTerm && { q: searchTerm }),
          ...(onlyGenerique && { generique: "true" }),
        });

        const response = await fetch(`api/references?${params}`, {
          credentials: "include",
          headers: {
            "Content-Type": "application/json",
          },
        });

        if (!response.ok) {
          if (response.status === 401) throw new Error("Session expirée");
          throw new Error(`Erreur API : ${response.status}`);
        }

        const contentType = response.headers.get("content-type");
        if (contentType && contentType.includes("application/json")) {
          const data = await response.json();
          setReferences(data.content || []);
          setTotalPages(data.totalPages || 0);
        } else {
          const text = await response.text();
          console.error("Réponse non JSON :", text);
          throw new Error("La réponse de l'API n'est pas du JSON");
        }
      } catch (err) {
        setError(err.message);
      } finally {
        setLoading(false);
      }
    },
    [searchTerm, onlyGenerique],
  );
  // Debounce pour la recherche
  useEffect(() => {
    if (debounceTimer) {
      clearTimeout(debounceTimer);
    }

    const timer = setTimeout(() => {
      fetchReferences(0, true);
    }, 300);

    setDebounceTimer(timer);

    return () => clearTimeout(timer);
  }, [searchTerm, onlyGenerique, fetchReferences]);
  useEffect(() => {
    const fetchReferences = async () => {
      setLoading(true);
      setError(null);

      try {
        const response = await fetch(
          `api/references?page=${currentPage}&size=${ITEMS_PER_PAGE}`,
          {
            credentials: "include",
            headers: {
              "Content-Type": "application/json",
            },
          },
        );
        if (!response.ok) {
          if (response.status === 401) throw new Error("Session expirée");
          throw new Error(`Erreur API : ${response.status}`);
        }

        const contentType = response.headers.get("content-type");
        if (contentType && contentType.includes("application/json")) {
          const data = await response.json();
          setReferences(data.content || []);
          setTotalPages(data.totalPages || 0);
        } else {
          const text = await response.text();
          console.error("Réponse non JSON :", text);
          throw new Error("La réponse de l'API n'est pas du JSON");
        }
      } catch (err) {
        setError(err.message);
      } finally {
        setLoading(false);
      }
    };

    fetchReferences();
  }, [currentPage]);

  const renderPagination = () => {
    if (totalPages <= 1) return null;

    const pageNumbers = [];
    const delta = 1;
    const left = Math.max(0, currentPage - delta);
    const right = Math.min(totalPages - 1, currentPage + delta);

    // Pages de début
    if (left === 0) {
      for (let i = 0; i <= Math.min(4, right); i++) {
        pageNumbers.push(i);
      }
    } else {
      pageNumbers.push(0);
      if (left > 1) pageNumbers.push("start-ellipsis");

      for (let i = left; i <= right; i++) {
        pageNumbers.push(i);
      }
    }

    // Pages de fin
    if (right < totalPages - 2) {
      if (right < totalPages - 3) pageNumbers.push("end-ellipsis");
      pageNumbers.push(totalPages - 1);
    } else if (right < totalPages - 1) {
      pageNumbers.push(totalPages - 1);
    }

    return (
      <div className="flex items-center justify-center px-4 sm:px-6 lg:px-8">
        <div className="flex gap-2">
          <button
            onClick={() => setCurrentPage((p) => Math.max(0, p - 1))}
            disabled={currentPage === 0}
            className="px-4 py-2 border hover:cursor-pointer text-sm border-gray-300 rounded-lg disabled:opacity-50 hover:bg-gray-50 transition-all font-medium"
          >
            Précédent
          </button>
          <span className="px-4 py-2 text-sm text-gray-700 font-medium">
            Page {currentPage + 1} sur {totalPages}
          </span>
          <button
            onClick={() =>
              setCurrentPage((p) => Math.min(totalPages - 1, p + 1))
            }
            disabled={currentPage === totalPages - 1}
            className="px-4 py-2 border border-gray-300 hover:cursor-pointer text-sm rounded-lg disabled:opacity-50 hover:bg-gray-50 transition-all font-medium"
          >
            Suivant
          </button>
        </div>
      </div>
    );
  };

  return (
    <div className={`min-h-screen ${styles.paddingY}`}>
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        {/* Header */}
        <div className="mb-9">
          <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
            <div>
              <h1 className="text-2xl font-bold text-gray-900 mb-1">
                Catalogue
              </h1>
              <p className="text-gray-600 text-sm">
                {totalPages > 0 && (
                  <>{totalPages * ITEMS_PER_PAGE} références disponibles</>
                )}
              </p>
            </div>
          </div>
          {/* Barre de recherche et filtres */}
          <div className="flex flex-row justify-between gap-4 w-full mt-6">
            {/* Recherche */}
            <div className="w-full">
              <div className="relative">
                <svg
                  className="absolute left-4 top-1/2 -translate-y-1/2 w-5 h-5 text-gray-400"
                  fill="none"
                  stroke="currentColor"
                  viewBox="0 0 24 24"
                >
                  <path
                    strokeLinecap="round"
                    strokeLinejoin="round"
                    strokeWidth={2}
                    d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z"
                  />
                </svg>
                <input
                  type="text"
                  placeholder="Ex: Paracétamol, Doliprane..."
                  value={searchTerm}
                  onChange={(e) => setSearchTerm(e.target.value)}
                  className="w-full pl-12 pr-4 py-2 border border-gray-200 rounded-2xl focus:ring-2 focus:ring-green-pigment focus:border-green-pigment transition-all duration-200 text-sm placeholder-gray-400"
                />
              </div>
            </div>

            {/* Filtre générique */}
            <div>
              <label className="flex w-[300px] items-center gap-3 py-2 px-4 bg-gray-50 rounded-2xl border border-gray-200 hover:bg-gray-100 transition-all cursor-pointer group">
                <input
                  type="checkbox"
                  checked={onlyGenerique}
                  onChange={(e) => setOnlyGenerique(e.target.checked)}
                  className="w-4.5 text-green-pigment bg-gray-100 border-gray-300 rounded transition-all duration-200"
                />
                <span className="font-semibold text-sm text-gray-900 group-hover:text-green-pigment transition-colors">
                  Génériques uniquement
                </span>
              </label>
            </div>
          </div>
        </div>

        {error ? (
          <div className="bg-red-50 border border-red-200 rounded-3xl p-8 mb-12 shadow-xl">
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
                onClick={() => {
                  setCurrentPage(0);
                  setError(null);
                }}
                className="px-6 py-3 bg-green-pigment text-white rounded-xl font-semibold hover:shadow-xl transition-all"
              >
                Réessayer
              </button>
            </div>
          </div>
        ) : loading ? (
          <div className="flex items-center justify-center py-32">
            <div className="flex flex-col items-center">
              <div className="animate-spin rounded-full h-16 w-16 border-b-2 border-green-pigment mb-6"></div>
              <p className="text-lg text-gray-600 font-medium">
                Chargement du catalogue...
              </p>
            </div>
          </div>
        ) : references.length === 0 ? (
          <div className="text-center py-32 bg-gray-50 rounded-3xl border-2 border-dashed border-gray-200">
            <div className="w-24 h-24 mx-auto mb-6 bg-gray-200 rounded-2xl flex items-center justify-center">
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
            <h3 className="text-2xl font-bold text-gray-900 mb-4">
              Catalogue vide
            </h3>
            <p className="text-xl text-gray-600 mb-8 max-w-md mx-auto">
              Aucune référence disponible pour le moment
            </p>
          </div>
        ) : (
          <>
            {/* Grille des références */}
            <div className="bg-white rounded-3xl shadow-xl overflow-hidden mb-9">
              <div className="px-6 pb-8 grid gap-3 grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 2xl:grid-cols-5">
                {references.map((ref) => (
                  <Link
                    key={ref.cip}
                    to={`/reference/${ref.cip}`}
                    className="group hover:shadow-xl transition-all duration-300 hover:-translate-y-1 block"
                  >
                    <div className="bg-linear-to-br from-gray-50 to-gray-100 rounded-2xl p-2 border border-gray-200 hover:border-green-200 hover:bg-green-50 group-hover:shadow-2xl h-full">
                      <Reference
                        nom={ref.libelleReference}
                        prix={ref.prix}
                        denomination={ref.denomination}
                        stockPhysique={ref.stockPhysique}
                        stockLogique={ref.stockLogique}
                      />
                    </div>
                  </Link>
                ))}
              </div>
            </div>

            {renderPagination()}
          </>
        )}
      </div>
    </div>
  );
}
