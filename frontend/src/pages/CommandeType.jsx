import React, { useState } from "react";
import CommandeTypeCard from "../components/box-commandetype.jsx";
import { styles } from "../styles";
import { commandesType } from "../constants/commandesType.js";

const CommandeType = () => {
  const [searchTerm, setSearchTerm] = useState("");

  // Filtrage simple par nom de commande
  const filteredCommandes = commandesType.filter((commande) =>
    commande.nom.toLowerCase().includes(searchTerm.toLowerCase())
  );

  return (
    <div className={`min-h-screen max-w-7xl mx-auto ${styles.paddingY} mt-6`}>
      <div>
        <h1 className="text-3xl font-bold mb-3 text-center">Commandes Types</h1>

        <div className="max-w-md mx-auto mb-6">
          <input
            type="text"
            placeholder="Rechercher une commande type..."
            className="w-full px-5 py-2 border-2 border-gray-300 rounded-lg outline-none text-center focus:border-green-pigment"
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
          />
        </div>
      </div>

      <div className="grid grid-cols-1 sm:grid-cols-2 md:grid-cols-3 gap-6 mb-8 px-4 max-w-6xl mx-auto items-stretch">
        {filteredCommandes.length > 0 ? (
          filteredCommandes.map((commande, idx) => (
            <CommandeTypeCard key={idx} commande={commande} />
          ))
        ) : (
          <p className="text-center text-gray-500 col-span-full">
            Aucune commande trouvée.
          </p>
        )}
      </div>
    </div>
  );
};

export default CommandeType;
