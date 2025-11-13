import image1 from "./1.png";
import image2 from "./2.png";
import image3 from "./3.png";
import image4 from "./4.png";

export const commandesType = [
  {
    id : 1,
    nom: "Kit Antidouleur",
    date: "09/11/2025",
    prix_total: 858,
    produits: [
      {
        nom: "Dafalgan 500mg",
        description: "Comprimé effervescent - Paracétamol",
        quantite: 5,
        prix: 50,
        image: image1,
      },
      {
        nom: "Doliprane 1000mg",
        description: "Comprimé - Paracétamol",
        quantite: 5,
        prix: 55,
        image: image2,
      },
      {
        nom: "Efferalgan Vitamine C",
        description: "Comprimé effervescent - Paracétamol + Vitamine C",
        quantite: 4,
        prix: 48,
        image: image3,
      },
      {
        nom: "Ibuprofène 400mg",
        description: "Comprimé pelliculé",
        quantite: 3,
        prix: 47,
        image: image4,
      },
    ],
  },
  {
    id : 2,
    nom: "Pack Premiers Secours",
    date: "09/11/2025",
    prix_total: 457,
    produits: [
      {
        nom: "Dafalgan 500mg",
        description: "Comprimé effervescent - Paracétamol",
        quantite: 3,
        prix: 35,
        image: image1,
      },
      {
        nom: "Doliprane 1000mg",
        description: "Comprimé - Paracétamol",
        quantite: 4,
        prix: 40,
        image: image2,
      },
      {
        nom: "Efferalgan Vitamine C",
        description: "Comprimé effervescent - Paracétamol + Vitamine C",
        quantite: 3,
        prix: 42,
        image: image3,
      },
      {
        nom: "Ibuprofène 400mg",
        description: "Comprimé pelliculé",
        quantite: 2,
        prix: 33,
        image: image4,
      },
    ],
  },
];
