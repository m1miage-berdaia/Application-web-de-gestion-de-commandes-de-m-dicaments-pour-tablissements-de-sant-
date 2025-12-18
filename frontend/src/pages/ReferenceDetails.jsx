import { useParams, Link } from "react-router-dom";
import { references } from "../constants/references";
import { StockBadge } from "../components/StockBadge";

export default function ReferenceDetails() {
    const { id } = useParams();
    const refId = Number(id);
    const reference = references.find((r) => r.id === refId);

    if (!reference) {
        return (
            <div className="min-h-screen max-w-4xl mx-auto py-8 px-4">
                <p>Référence introuvable.</p>
                <Link to="/" className="text-cerulean underline">
                    Retour au catalogue
                </Link>
            </div>
        );
    }

    return (
        <div className="min-h-screen max-w-6xl mx-auto py-8 px-4">
            {/* lien retour */}
            <Link
                to="/"
                className="text-cerulean-crayola hover:text-blue-jeans underline mb-4 inline-block"
            >
                ← Retour au catalogue
            </Link>

            <div className="grid grid-cols-1 md:grid-cols-2 gap-8 bg-white rounded-2xl shadow-lg p-6">
                <div className="flex flex-col gap-4">
                    <div className="flex justify-center items-center rounded-2xl border border-gray-200 bg-gray-50 p-4">
                        <img
                            src={reference.image}
                            alt={reference.nom}
                            className="max-w-md h-72 object-contain rounded-xl"
                        />
                    </div>
                </div>

                {/* INFORMATIONS PRODUIT (texte, prix, boutons, etc.) */}
                <div className="flex flex-col gap-4">
                    {/* catégorie + nom + badge stock */}
                    <div>
                        <p className="text-xs uppercase tracking-wide text-gray-400">
                            Médicament
                        </p>
                        <div className="flex items-center gap-2">
                            <h1 className="text-2xl font-bold text-gray-900">
                                {reference.nom}
                            </h1>
                            <StockBadge stock={reference.stockPhysique} />
                        </div>
                    </div>

                    {/* prix + éventuellement prix barré si tu veux */}
                    <div className="flex items-baseline gap-3">
                        <p className="text-2xl font-bold text-green-pigment">
                            {reference.prix.toFixed(2)} €
                        </p>
                        {/* exemple prix barré (optionnel) */}
                        {/* <p className="text-sm text-gray-400 line-through">
              14.90 €
            </p> */}
                    </div>

                    {/* description courte */}
                    <p className="text-sm text-gray-600 leading-relaxed">
                        {reference.description}
                    </p>

                    <div className="flex flex-wrap gap-2 text-xs">
            <span className="px-3 py-1 rounded-full bg-sheen-green/20 text-shamrock-green font-medium">
              {reference.formePharmaceutique}
            </span>
                        <span className="px-3 py-1 rounded-full bg-blue-jeans/10 text-cerulean-crayola font-medium">
              {reference.voieAdministration}
            </span>
                        <span className="px-3 py-1 rounded-full bg-dark-pastel-green/10 text-dark-pastel-green font-medium">
              {reference.typeGenerique}
            </span>
                    </div>


                    <div className="space-y-1 text-sm text-gray-700">
                        <p>
                            <span className="font-semibold">Fabricant :</span>{" "}
                            {reference.fabricant}
                        </p>
                        <p>
                            <span className="font-semibold">Prescription :</span>{" "}
                            {reference.prescription}
                        </p>
                        <p>
                            <span className="font-semibold">Substance :</span>{" "}
                            {reference.substance}
                        </p>
                    </div>

                    <div className="flex flex-wrap items-center gap-3 pt-2">
                        {/* quantité, simple champ pour plus tard */}
                        <div className="flex items-center border border-gray-300 rounded-full overflow-hidden">
                            <button
                                type="button"
                                className="px-3 py-1 text-gray-600 hover:bg-gray-100"
                            >
                                -
                            </button>
                            <span className="px-4 py-1 text-sm">1</span>
                            <button
                                type="button"
                                className="px-3 py-1 text-gray-600 hover:bg-gray-100"
                            >
                                +
                            </button>
                        </div>

                        <button
                            type="button"
                            className="px-5 py-2 rounded-full bg-green-pigment text-white text-sm font-semibold hover:bg-shamrock-green transition"
                        >
                            Ajouter au panier
                        </button>
                    </div>

                    {/* zone tags / infos supplémentaires */}
                    <div className="pt-3 border-t border-gray-100 text-xs text-gray-500 space-y-1">
                        <p>
                            <span className="font-semibold">Indisponibilité :</span>{" "}
                            {reference.indisponibilite ? "Indisponible" : "Disponible"}
                        </p>
                    </div>
                </div>
            </div>
        </div>
    );
}
