export function StockBadge({ stock }) {
    if (stock === 0) {
        return (
            <span className="ml-2 inline-flex items-center rounded-full bg-red-100 px-3 py-1 text-xs font-semibold text-red-700">
        Epuisé
      </span>
        );
    }

    if (stock < 10) {
        return (
            <span className="ml-2 inline-flex items-center rounded-full bg-orange-100 px-3 py-1 text-xs font-semibold text-orange-700">
        Presque Epuisé
      </span>
        );
    }

    return (
        <span className="ml-2 inline-flex items-center rounded-full bg-green-100 px-3 py-1 text-xs font-semibold text-green-700">
      En Stock
    </span>
    );
}
