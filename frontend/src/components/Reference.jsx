import { StockBadge } from "./StockBadge";

export const Reference = ({ nom, prix, stockPhysique, denomination }) => {
  const isPromo = false; // placeholder si un jour tu ajoutes des promos

  return (
    <div className="flex flex-col h-full rounded-2xl bg-white/80 border border-gray-200 shadow-sm group hover:shadow-xl hover:border-green-pigment hover:bg-white transition-all duration-200 py-4 px-2">
      <p className="font-semibold text-gray-900 text-xs leading-snug line-clamp-2 group-hover:text-green-pigment transition-colors">
        {denomination}
      </p>
      <h3 className="text-xs mt-1 text-gray-700 leading-snug line-clamp-1 group-hover:text-green-pigment transition-colors">
        {nom}
      </h3>

      {/* Footer / prix */}
      <div className="mt-auto pt-2 border-gray-100 ">
        <div className="m-1 flex items-center justify-between gap-2">
          <StockBadge stock={stockPhysique} />
          {isPromo && (
            <span className="inline-flex px-2 py-0.5 rounded-full text-[10px] font-semibold bg-red-100 text-red-700 border border-red-200 uppercase tracking-wide">
              Promo
            </span>
          )}
        </div>
        <div className="flex flex-row gap-3 items-center ">
          <span className="text-xs text-gray-500">Prix unitaire</span>
          <span className="text-sm font-bold text-green-pigment">
            {prix?.toFixed(2)} €
          </span>
        </div>
      </div>
    </div>
  );
};
