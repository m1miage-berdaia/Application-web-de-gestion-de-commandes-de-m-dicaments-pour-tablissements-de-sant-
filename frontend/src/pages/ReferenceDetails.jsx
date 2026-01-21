import { useParams, Link } from "react-router-dom";
import { useState, useEffect } from "react";
import { StockBadge } from "../components/StockBadge";
import { styles } from "../styles";

export default function ReferenceDetails() {
  const { id } = useParams();
  const [reference, setReference] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [quantity, setQuantity] = useState(1);

  useEffect(() => {
    if (!id) {
      setError("ID manquant");
      setLoading(false);
      return;
    }

    const fetchReference = async () => {
      setLoading(true);
      setError(null);

      try {
        const response = await fetch(`/api/references/${id}`, {
          credentials: "include",
          headers: {
            "Content-Type": "application/json",
          },
        });
        const contentType = response.headers.get("content-type");

        if (!contentType?.includes("application/json")) {
          const text = await response.text();
          throw new Error("Réponse API invalide (HTML au lieu de JSON)");
        }

        if (!response.ok) {
          if (response.status === 401) throw new Error("Session expirée");
          if (response.status === 404) throw new Error("Référence introuvable");
          throw new Error(`Erreur API : ${response.status}`);
        }

        const data = await response.json();
        setReference(data);
      } catch (err) {
        setError(err.message);
      } finally {
        setLoading(false);
      }
    };

    fetchReference();
  }, [id]);

  const increment = () => setQuantity((q) => q + 1);
  const decrement = () => setQuantity((q) => Math.max(1, q - 1));

  if (loading) {
    return (
      <div
        className={`min-h-screen ${styles.paddingY} flex items-center justify-center`}
      >
        <p className="text-lg">Chargement de la référence...</p>
      </div>
    );
  }

  if (error || !reference) {
    return (
      <div className={`min-h-screen max-w-4xl mx-auto ${styles.paddingY}`}>
        <p className="mb-2 text-red-500">{error || "Référence introuvable."}</p>
        <Link to="/catalogue" className="text-cerulean hover:underline">
          Retour au catalogue
        </Link>
      </div>
    );
  }

  return (
    <div className={`min-h-screen max-w-7xl mx-auto ${styles.paddingY}`}>
      {/* lien retour */}
      <Link
        to="/catalogue"
        className="inline-flex items-center text-green-pigment hover:text-green-700 font-semibold mb-2"
      >
        <svg
          className="w-5 h-5 mr-1"
          fill="none"
          stroke="currentColor"
          viewBox="0 0 24 24"
        >
          <path
            strokeLinecap="round"
            strokeLinejoin="round"
            strokeWidth={2}
            d="M15 19l-7-7 7-7"
          />
        </svg>
        Retour catalogue
      </Link>

      <div className="bg-white rounded-2xl shadow-xl p-8">
        <div className="flex flex-col gap-6">
          {/* catégorie + nom */}
          <div>
            <p className="text-xs uppercase tracking-wider text-gray-400 mb-6">
              Médicament
            </p>
            <div className="flex items-center justify-between">
              <h1 className="text-2xl font-bold text-gray-900 line-clamp-2">
                {reference.specialite?.denomination}
              </h1>
              <StockBadge stock={reference.stockPhysique} />
            </div>
          </div>

          {/* prix */}
          <div className="flex items-baseline gap-3">
            <p className="text-2xl font-bold text-green-pigment">
              {reference.prix.toFixed(2)} €
            </p>
          </div>

          {/* description */}
          <p className="text-gray-600 leading-relaxed max-w-3xl text-sm line-clamp-3">
            {reference.libelleReference}
          </p>

          {/* tags */}
          <div className="flex flex-wrap gap-2">
            {reference.specialite?.formePharmaceutique && (
              <span className="px-3 py-1 rounded-full bg-sheen-green/20 text-shamrock-green text-xs font-medium">
                {reference.specialite.formePharmaceutique}
              </span>
            )}
            {reference.specialite?.voieAdministration && (
              <span className="px-3 py-1 rounded-full bg-blue-jeans/10 text-cerulean-crayola text-xs font-medium">
                {reference.specialite.voieAdministration}
              </span>
            )}
            {reference.specialite?.groupeGenerique?.libelleGroupe && (
              <span className="px-3 py-1 rounded-full bg-dark-pastel-green/10 text-dark-pastel-green text-xs font-medium line-clamp-1">
                {reference.specialite.groupeGenerique.libelleGroupe}
              </span>
            )}
          </div>

          <div className="grid grid-cols-1 sm:grid-cols-2 gap-4 text-sm text-gray-700">
            {reference.specialite?.titulaire && (
              <p title={reference.specialite.titulaire}>
                <span className="font-semibold">Fabricant :</span>
                <span>{reference.specialite.titulaire}</span>
              </p>
            )}
            {/* <p>
              <span className="font-semibold">Stock physique :</span>{" "}
              {reference.stockPhysique}
            </p>
            <p>
              <span className="font-semibold">Stock logique :</span>{" "}
              {reference.stockLogique}
            </p> */}
          </div>

          {/* actions */}
          <div className="pt-4 border-t border-gray-100">
            <div className="flex flex-col sm:flex-row items-start sm:items-center gap-4">
              {/* compteur */}
              <div className="flex items-center bg-gray-100 rounded-full">
                <button
                  onClick={decrement}
                  className="w-10 h-10 flex items-center justify-center rounded-full text-lg font-bold text-gray-600 hover:bg-gray-200 transition-all"
                >
                  −
                </button>
                <span className="w-10 text-center font-semibold text-gray-800">
                  {quantity}
                </span>
                <button
                  onClick={increment}
                  className="w-10 h-10 flex items-center justify-center rounded-full text-lg font-bold text-gray-600 hover:bg-gray-200 transition-all"
                >
                  +
                </button>
              </div>

              {/* bouton panier */}
              <button
                type="button"
                disabled={reference.stockPhysique === 0}
                className="px-8 py-2 rounded-full bg-green-pigment text-white text-sm font-semibold disabled:bg-gray-400 disabled:cursor-not-allowed hover:bg-shamrock-green active:scale-95 transition-all shadow-lg"
              >
                Ajouter {quantity} au panier
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}
