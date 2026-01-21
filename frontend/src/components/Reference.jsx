import { useState } from "react";

export const Reference = ({ nom, prix, stockPhysique, stockLogique }) => {
  const [adding, setAdding] = useState(false);

  const handleAddToCart = async (e) => {
    e.stopPropagation();
    if (adding) return;

    setAdding(true);
    try {
      // TODO: Remplacer par vraie API
      await new Promise((resolve) => setTimeout(resolve, 1000));
      alert("Ajouté au panier !");
    } catch (error) {
      console.error("Erreur ajout panier:", error);
    } finally {
      setAdding(false);
    }
  };

  const stockDispo = stockPhysique || 0;
  const isInStock = stockDispo > 0;
  const stockClass = isInStock
    ? "bg-green-100 text-green-800 border-green-200"
    : "bg-gray-100 text-gray-600 border-gray-200";

  return (
    <div className="flex flex-col h-full">
      {/* Nom et description */}
      <div className="mb-2 h-2/3">
        <h3 className="font-semibold text-gray-900 text-sm leading-tight line-clamp-3 mb-2 group-hover:text-green-pigment transition-colors">
          {nom}
        </h3>

        {/* Stocks */}
        {/* {(stockPhysique !== undefined || stockLogique !== undefined) && (
          <div className="flex gap-2 mb-3">
            <span className={`inline-flex px-2.5 py-1 rounded-full text-xs font-semibold border ${stockClass}`}>
              Stock: {stockPhysique ?? 0}
            </span>
            {stockLogique !== undefined && (
              <span className="inline-flex px-2.5 py-1 rounded-full text-xs font-semibold bg-blue-100 text-blue-800 border-blue-200">
                Logique: {stockLogique}
              </span>
            )}
          </div>
        )} */}
      </div>

      {/* Prix */}
      <div className="mb-3">
        <div className="text-sm font-bold text-blue-jeans">
          {prix?.toFixed(2)} €
        </div>
      </div>

      {/* Bouton action */}
      <button
        onClick={handleAddToCart}
        disabled={!isInStock || adding}
        className="px-8 py-2 rounded-full bg-green-pigment text-white text-sm  disabled:bg-gray-400 disabled:cursor-not-allowed hover:bg-shamrock-green active:scale-95 transition-all shadow-lg"
      >
        Ajouter
      </button>
    </div>
  );
};
