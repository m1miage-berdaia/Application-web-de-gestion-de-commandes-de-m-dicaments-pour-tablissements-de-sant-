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
  const [isEditing, setIsEditing] = useState(false);

  // États pour les modales
  const [showPrescriptionsModal, setShowPrescriptionsModal] = useState(false);
  const [prescriptions, setPrescriptions] = useState([]);
  const [showSuccessModal, setShowSuccessModal] = useState(false);
  const [addingToCart, setAddingToCart] = useState(false);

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

  const handleQuantityChange = (newValue) => {
    setQuantity(newValue);
  };

  const increment = () => {
    handleQuantityChange(quantity + 1);
  };

  const decrement = () => {
    if (quantity > 1) {
      handleQuantityChange(quantity - 1);
    }
  };

  // Vérifier prescriptions ET ajouter au panier
  const checkPrescriptions = async () => {
    try {
      const response = await fetch(`/api/references/${id}/prescriptions`, {
        credentials: "include",
      });

      if (!response.ok || response.status === 404) {
        // Aucune prescription → ajout direct
        addToCart();
        return;
      }

      const data = await response.json();

      if (data && data.length > 0) {
        // Prescriptions présentes → popup
        setPrescriptions(data);
        setShowPrescriptionsModal(true);
      } else {
        // Liste vide → ajout direct
        addToCart();
      }
    } catch (err) {
      // Erreur → ajout direct (fail safe)
      console.error("Erreur prescriptions:", err);
      addToCart();
    }
  };

  // Ajouter au panier
  const addToCart = async () => {
    setAddingToCart(true);
    try {
      const response = await fetch("/api/commandes/panier/lignes", {
        method: "POST",
        credentials: "include",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          cip: parseInt(id),
          quantite: quantity,
        }),
      });

      if (!response.ok) throw new Error("Erreur ajout panier");

      setShowSuccessModal(true);
      setQuantity(1); // Reset quantité
    } catch (err) {
      console.error("Erreur ajout panier:", err);
    } finally {
      setAddingToCart(false);
    }
  };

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
              {reference.prix?.toFixed(2)} €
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
            {reference.specialite?.typeGenerique && (
              <span className="px-3 py-1 rounded-full bg-purple-100 text-purple-700 text-xs font-medium">
                {reference.specialite.typeGenerique}
              </span>
            )}
          </div>

          {/* Substances actives */}
          {reference.specialite?.substances &&
            reference.specialite.substances.length > 0 && (
              <div className="space-y-2">
                <p className="font-semibold text-gray-900 text-sm">
                  Substances actives :
                </p>
                <div className="grid grid-cols-1 gap-2">
                  {reference.specialite.substances.map((substance, index) => (
                    <div
                      key={index}
                      className="flex items-center gap-2 p-3 bg-gray-50 rounded-xl text-sm"
                    >
                      <span className="font-medium text-gray-900">
                        {substance.denominationSubstance}
                      </span>
                      <span className="text-gray-600">
                        ({substance.dosageSubstance})
                      </span>
                    </div>
                  ))}
                </div>
              </div>
            )}

          <div className="grid grid-cols-1 sm:grid-cols-2 gap-4 text-sm text-gray-700">
            {reference.specialite?.titulaire && (
              <p title={reference.specialite.titulaire}>
                <span className="font-semibold">Fabricant :</span>
                <span>{reference.specialite.titulaire}</span>
              </p>
            )}
            {reference.specialite?.groupeGenerique?.libelleGroupe && (
              <p title={reference.specialite.groupeGenerique.libelleGroupe}>
                <span className="font-semibold">Groupe générique :</span>
                <span className="line-clamp-1">
                  {reference.specialite.groupeGenerique.libelleGroupe}
                </span>
              </p>
            )}
          </div>

          {/* actions */}
          <div className="pt-4 border-t border-gray-100">
            <div className="flex flex-col sm:flex-row items-start sm:items-center gap-4">
              {/* compteur */}
              <div className="flex items-center bg-gray-100 rounded-full">
                <button
                  onClick={decrement}
                  className="w-10 h-10 flex hover:cursor-pointer items-center justify-center rounded-full text-lg font-bold text-gray-600 hover:bg-gray-200 transition-all"
                >
                  −
                </button>

                {/* Input éditable ou span */}
                {isEditing ? (
                  <input
                    type="number"
                    min="1"
                    defaultValue={quantity}
                    onBlur={(e) => {
                      const newValue = parseInt(e.target.value) || 1;
                      handleQuantityChange(newValue);
                      setIsEditing(false);
                    }}
                    onKeyDown={(e) => {
                      if (e.key === "Enter") {
                        const newValue = parseInt(e.target.value) || 1;
                        handleQuantityChange(newValue);
                        setIsEditing(false);
                      }
                    }}
                    autoFocus
                    className="w-10 text-center font-semibold text-gray-800 bg-transparent border-0 focus:outline-none focus:ring-2 focus:ring-blue-500 rounded focus:bg-white text-sm"
                  />
                ) : (
                  <button
                    onClick={() => setIsEditing(true)}
                    className="w-10 text-center font-semibold text-gray-800 hover:bg-gray-200 px-2 py-2 transition-all hover:cursor-pointer"
                  >
                    {quantity}
                  </button>
                )}

                <button
                  onClick={increment}
                  className="w-10 h-10 flex hover:cursor-pointer items-center justify-center rounded-full text-lg font-bold text-gray-600 hover:bg-gray-200 transition-all"
                >
                  +
                </button>
              </div>

              {/* bouton panier */}
              <button
                onClick={checkPrescriptions}
                disabled={addingToCart || reference.stockPhysique === 0}
                className="px-8 py-2 rounded-full bg-green-pigment text-white text-sm font-semibold disabled:bg-gray-400 disabled:cursor-not-allowed hover:cursor-pointer hover:bg-shamrock-green active:scale-95 transition-all shadow-lg"
              >
                {addingToCart ? "Ajout..." : `Ajouter ${quantity} au panier`}
              </button>
            </div>
          </div>
        </div>
      </div>

      {/* Modal prescriptions - INCHANGÉE */}
      {showPrescriptionsModal && (
        <div className="fixed inset-0 bg-black/50 backdrop-blur-sm flex items-center justify-center z-50 p-4">
          <div className="bg-white rounded-3xl p-6 w-full max-w-md shadow-2xl max-h-[80vh] overflow-y-auto">
            <div className="flex items-start gap-3 mb-6">
              <div className="w-12 h-12 bg-blue-100 rounded-2xl flex items-center justify-center flex-shrink-0 mt-0.5">
                <svg
                  className="w-6 h-6 text-blue-jeans"
                  fill="none"
                  stroke="currentColor"
                  viewBox="0 0 24 24"
                >
                  <path
                    strokeLinecap="round"
                    strokeLinejoin="round"
                    strokeWidth={2}
                    d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z"
                  />
                </svg>
              </div>
              <div>
                <h2 className="text-xl font-bold text-gray-900">
                  Prescriptions requises
                </h2>
                <p className="text-gray-600 text-sm mt-1">
                  Consultez les conditions pour {quantity} unité(s)
                </p>
              </div>
            </div>

            <div className="space-y-3 mb-6">
              {prescriptions.map((prescription, index) => (
                <div
                  key={index}
                  className="flex items-start gap-3 p-3 bg-gray-50 rounded-xl"
                >
                  <div className="w-5 h-5 bg-blue-100 rounded-full flex items-center justify-center flex-shrink-0 mt-0.5">
                    <svg
                      className="w-3 h-3 text-blue-jeans"
                      fill="currentColor"
                      viewBox="0 0 20 20"
                    >
                      <path
                        fillRule="evenodd"
                        d="M18 10a8 8 0 11-16 0 8 8 0 0116 0zm-7-4a1 1 0 11-2 0 1 1 0 012 0zM9 9a1 1 0 000 2v3a1 1 0 001 1h1a1 1 0 100-2v-3a1 1 0 00-1-1H9z"
                        clipRule="evenodd"
                      />
                    </svg>
                  </div>
                  <p className="text-sm text-gray-900">
                    {prescription.condition}
                  </p>
                </div>
              ))}
            </div>

            <div className="flex gap-3 pt-4 border-t border-gray-200">
              <button
                onClick={() => setShowPrescriptionsModal(false)}
                className="flex-1 px-6 py-3 text-sm rounded-2xl border-2 border-gray-200 text-gray-700 font-semibold hover:bg-gray-50 hover:border-gray-300 transition-all"
              >
                Annuler
              </button>
              <button
                onClick={() => {
                  setShowPrescriptionsModal(false);
                  addToCart();
                }}
                disabled={addingToCart}
                className="flex-1 px-6 py-3 text-sm rounded-2xl bg-green-pigment text-white font-semibold hover:bg-shamrock-green active:scale-[0.98] transition-all disabled:opacity-50"
              >
                Confirmer & Ajouter
              </button>
            </div>
          </div>
        </div>
      )}

      {/* Modal succès - adapté */}
      {showSuccessModal && (
        <div className="fixed inset-0 bg-black/30 backdrop-blur-sm flex items-center justify-center z-50 p-4">
          <div className="bg-white rounded-3xl p-8 w-full max-w-sm shadow-2xl text-center">
            <div className="w-15 h-15 mx-auto mb-6 bg-green-100 rounded-3xl flex items-center justify-center">
              <svg
                className="w-8 h-8 text-green-pigment"
                fill="none"
                stroke="currentColor"
                viewBox="0 0 24 24"
              >
                <path
                  strokeLinecap="round"
                  strokeLinejoin="round"
                  strokeWidth={2}
                  d="M5 13l4 4L19 7"
                />
              </svg>
            </div>
            <h3 className="text-xl font-bold text-gray-900 mb-2">
              Ajouté au panier !
            </h3>
            <p className="text-gray-600 mb-8 text-sm">
              {quantity} x {reference.specialite?.denomination?.slice(0, 40)}...
            </p>
            <button
              onClick={() => setShowSuccessModal(false)}
              className="w-full px-6 py-3 text-sm hover:cursor-pointer bg-green-pigment text-white rounded-2xl font-semibold hover:bg-shamrock-green transition-all shadow-lg"
            >
              Continuer
            </button>
          </div>
        </div>
      )}
    </div>
  );
}
