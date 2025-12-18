import React from "react";
import { useNavigate } from "react-router-dom";

const CommandeTypeCard = ({ commande }) => {
  const navigate = useNavigate();

  const handleClick = () => {
    navigate(`/commande-type/${(commande.id)}`);
  };

  return (
    <div
      className="w-full bg-white shadow-lg rounded-lg p-4 flex flex-col hover:shadow-xl transition-shadow duration-200 cursor-pointer"
      onClick={handleClick}
    >
      {/* Grid des images */}
      <div className="grid grid-cols-2 gap-3 mb-4">
        {commande.produits.slice(0, 4).map((p, idx) => (
          <div
            key={idx}
            className="aspect-square relative overflow-hidden rounded-lg"
          >
            <img
              src={p.image}
              alt={`Image ${idx + 1}`}
              className="w-full h-full object-contain bg-gray-50 p-2"
            />
          </div>
        ))}
      </div>

      {/* Infos */}
      <div className="flex-grow">
        <h3 className="text-xl font-semibold mb-2 text-center">
          {commande.nom}
        </h3>
        <p className="text-gray-500 text-sm text-center mb-2">
          Créée le {commande.date}
        </p>
        <p className="font-semibold text-lg text-center mb-4">
          Prix total : {commande.prix_total}€
        </p>
      </div>

      {/* Bouton */}
      <div className="flex justify-center">
        <button
          className="text-[15px] border flex justify-center items-center bg-white border-green-pigment text-green-pigment hover:bg-green-pigment hover:text-white font-normal hover:font-semibold px-6 py-2 rounded-lg transition-all duration-200 active:bg-green-700 whitespace-nowrap"
          onClick={(e) => {
            e.stopPropagation();
            alert("Ajouté au panier !");
          }}
        >
          Ajouter au Panier
        </button>
      </div>
    </div>
  );
};

export default CommandeTypeCard;
