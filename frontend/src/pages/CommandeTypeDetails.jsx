import React from "react";
import { useParams, useNavigate } from "react-router-dom";
import { styles } from "../styles";
import { commandesType } from "../constants/commandesType.js";

const CommandeTypeDetails = () => {
  const { id } = useParams();
  const navigate = useNavigate();

  // Trouver la commande correspondante par nom (case insensitive)
 const commande = commandesType.find((c) => c.id === Number(id));

  // Gestion de l'absence de commande
  if (!commande) {
    return (
      <div className={`min-h-screen flex flex-col items-center justify-center ${styles.paddingY}`}>
        <h1 className="text-2xl font-bold mb-4 text-center text-gray-700">
          Commande introuvable
        </h1>
        <button
          onClick={() => navigate(-1)}
          className="text-[16px] border flex justify-center items-center bg-white border-green-pigment text-green-pigment hover:bg-green-pigment hover:text-white font-medium px-6 py-2 rounded-lg transition-all duration-200"
        >
          ← Retour
        </button>
      </div>
    );
  }

  const totalPrix = commande.produits.reduce(
    (sum, produit) => sum + produit.prix * produit.quantite,
    0
  );

  return (
    <div className={`min-h-screen max-w-7xl mx-auto ${styles.paddingY} mt-6`}>
      <h1 className="text-3xl font-bold mb-6 text-center">{commande.nom}</h1>

      <div className="bg-white shadow-lg rounded-lg overflow-hidden max-w-4xl mx-auto">
        <div className="p-6">
          <div className="mb-6">
            <h2 className="text-xl font-semibold mb-4">Liste des Produits</h2>
            <div className="space-y-4">
              {commande.produits.map((produit, index) => (
                <div
                  key={index}
                  className="flex items-center p-4 border border-gray-300 rounded-lg hover:bg-gray-50 transition"
                >
                  <div className="w-20 h-20 mr-4 flex-shrink-0">
                    <img
                      src={produit.image}
                      alt={produit.nom}
                      className="w-full h-full object-contain"
                    />
                  </div>
                  <div className="flex-grow">
                    <h3 className="font-semibold text-lg">{produit.nom}</h3>
                    <p className="text-gray-600">{produit.description}</p>
                    <div className="flex justify-between items-center mt-2">
                      <div>
                        <span className="text-gray-500">
                          Quantité: {produit.quantite}
                        </span>
                        <span className="text-gray-500 ml-4">
                          Prix unitaire: {produit.prix}€
                        </span>
                      </div>
                      <span className="font-medium">
                        Sous-total: {produit.prix * produit.quantite}€
                      </span>
                    </div>
                  </div>
                </div>
              ))}
            </div>
          </div>

          <div className="border-t border-gray-300 pt-4">
            <div className="flex justify-between items-center mb-4">
              <span className="text-xl font-semibold">Total</span>
              <span className="text-xl font-bold">{totalPrix}€</span>
            </div>

            <div className="flex justify-center">
              <button
                className="text-[18px] border flex justify-center items-center bg-white border-green-pigment text-green-pigment hover:bg-green-pigment hover:text-white font-normal hover:font-semibold px-20 py-2 rounded-lg transition-all duration-200 active:bg-green-700 whitespace-nowrap"
                onClick={(e) => {
                  e.stopPropagation();
                  alert("Ajouté au panier !");
                }}
              >
                Ajouter au Panier
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
};

export default CommandeTypeDetails;
