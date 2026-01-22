import { styles } from "../styles";
import { useState, useEffect } from "react";
import { useParams, Link, useNavigate } from "react-router-dom";
import html2canvas from "html2canvas";
import { jsPDF } from "jspdf";
import logoSrc from "../assets/logo.png";
import SuccessPopup from "../components/SuccessPopup.jsx";

const ETAT_BADGES = {
  PANIER: "bg-yellow-100 text-yellow-800 border-yellow-200",
  EN_COURS: "bg-blue-100 text-blue-800 border-blue-200",
  VALIDEE: "bg-green-100 text-green-800 border-green-200",
  LIVREE: "bg-indigo-100 text-indigo-800 border-indigo-200",
  ANNULEE: "bg-red-100 text-red-800 border-red-200",
};

export default function CommandeDetails({ user }) {
  const { id } = useParams();
  const navigate = useNavigate();
  const [commande, setCommande] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [updating, setUpdating] = useState(false);

  // États pour le popup de création de type
  const [showTypeModal, setShowTypeModal] = useState(false);
  const [nomType, setNomType] = useState("");
  const [typeError, setTypeError] = useState("");

  // État pour la popup de succès
  const [showSuccessPopup, setShowSuccessPopup] = useState(false);
  const [successNomType, setSuccessNomType] = useState("");
  const [commandeTypeDone, setCommandeTypeDone] = useState(false);
  const [downloadingPDF, setDownloadingPDF] = useState(false);

  const handleDownloadPDF = async () => {
    setDownloadingPDF(true);
    try {
      console.log(`Génération PDF commande ${id}...`);

      await new Promise((resolve) => setTimeout(resolve, 200));

      const printContainer = document.createElement("div");
      printContainer.style.cssText = `
      position: absolute !important; top: -9999px !important; left: -9999px !important;
      width: 750px !important; background: white !important; padding: 30px !important;
      font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif !important;
      color: #111827 !important; line-height: 1.6 !important;
      box-sizing: border-box !important;
    `;

      // === LIGNE 1 : Logo | Employé ===
      const ligne1Div = document.createElement("div");
      ligne1Div.style.cssText =
        "display: flex; justify-content: space-between; align-items: flex-start; margin-bottom: 20px;";

      ligne1Div.innerHTML = `
  <!-- LOGO GAUCHE -->
  <div style="flex-shrink: 0;">
    <img src="${logoSrc}" alt="Logo" style="width: 200px; height: auto; object-fit: contain;">
  </div>
  
  <!-- EMPLOYÉ DROITE -->
  <div style="text-align: right;">
    <p style="font-size: 22px; font-weight: 700; color: #111827; margin: 0 0 8px 0;">${user.prenom} ${user.nom.toUpperCase()}</p>
    <p style="font-size: 14px; color: #6b7280; margin: 0 0 4px 0;">${user.email}</p>
    <p style="font-size: 14px; color: #6b7280; margin: 0;">${user.telephone}</p>
  </div>
`;
      printContainer.appendChild(ligne1Div);

      // === ÉTABLISSEMENT EN DESSOUS ===
      const etablissementDiv = document.createElement("div");
      etablissementDiv.style.cssText =
        "background: linear-gradient(135deg, #f8fafc 0%, #f1f5f9 100%); padding: 16px 20px; border-radius: 12px; border-left: 5px solid #10b981; margin-bottom: 25px; font-size: 15px;";
      etablissementDiv.innerHTML = `
  <div style="display: flex; align-items: center; gap: 12px;">
    <div>
      <strong style="color: #111827; font-size: 16px;">${user.etablissement.nom}</strong><br>
      <span style="color: #6b7280;">${user.etablissement.adresse}, ${user.etablissement.codePostal}</span><br>
      <span style="color: #059669; font-weight: 600; text-transform: uppercase;">${user.etablissement.type}</span>
    </div>
  </div>
`;
      printContainer.appendChild(etablissementDiv);

      // === LIGNE 2 : Commande À GAUCHE ===
      const commandeDiv = document.createElement("div");
      commandeDiv.style.cssText = "margin-bottom: 20px; padding-left: 4px; ";
      commandeDiv.innerHTML = `
  <h1 style="font-size: 20px; font-weight: 700; color: #059669; margin: 0 0 8px 0; letter-spacing: -0.02em;">Commande #${commande.ncommande}</h1>
  <p style="font-size: 15px; color: #374151; font-weight: 500; margin: 0;">${new Date(commande.dateCommande).toLocaleDateString("fr-FR", { weekday: "long", year: "numeric", month: "long", day: "numeric" })}</p>
`;
      printContainer.appendChild(commandeDiv);

      // === INFOS PRINCIPALES (SANS ÉTAT) ===
      const infosDiv = document.createElement("div");
      infosDiv.innerHTML = `
  <div style="padding: 15px; margin-bottom: 20px;">
    <p style="font-size: 14px; color: #6b7280; font-weight: 500; text-transform: uppercase; letter-spacing: 0.05em;">Type de commande</p>
    <span style="font-size: 18px; font-weight: 700; color: ${isTypeCommande ? "#059669" : "#6b7280"};">${isTypeCommande ? commande.nomType : "Standard"}</span>
  </div>
`;
      printContainer.appendChild(infosDiv);

      // === TABLEAU (inchangé) ===
      if (commande.lignes && commande.lignes.length > 0) {
        const tableDiv = document.createElement("div");
        tableDiv.style.cssText =
          "background: white !important; border: 2px solid #e5e7eb !important; border-radius: 16px !important; overflow: hidden !important; box-shadow: 0 10px 25px rgba(0,0,0,0.1) !important;";

        let tableHTML = `
        <div style="padding: 25px 0 0 25px; border-bottom: 2px solid #f3f4f6;">
          <h2 style="font-size: 20px; font-weight: bold; color: #111827; margin: 0;">Détails de la commande</h2>
        </div>
        <div style="overflow-x: auto;">
          <table style="width: 100%; border-collapse: collapse; font-size: 14px;">
            <thead style="background: #f9fafb;">
              <tr>
                <th style="padding: 16px; text-align: left; font-weight: 600; color: #6b7280; font-size: 12px; text-transform: uppercase; letter-spacing: 0.05em; border-bottom: 2px solid #e5e7eb;">Référence</th>
                <th style="padding: 16px; text-align: left; font-weight: 600; color: #6b7280; font-size: 12px; text-transform: uppercase; letter-spacing: 0.05em; border-bottom: 2px solid #e5e7eb;">Description</th>
                <th style="padding: 16px; text-align: right; font-weight: 600; color: #6b7280; font-size: 12px; text-transform: uppercase; letter-spacing: 0.05em; border-bottom: 2px solid #e5e7eb;">Qté</th>
                <th style="padding: 16px; text-align: right; font-weight: 600; color: #6b7280; font-size: 12px; text-transform: uppercase; letter-spacing: 0.05em; border-bottom: 2px solid #e5e7eb;">Prix unitaire</th>
                <th style="padding: 16px; text-align: right; font-weight: 600; color: #6b7280; font-size: 12px; text-transform: uppercase; letter-spacing: 0.05em; border-bottom: 2px solid #e5e7eb;">Total</th>
                <th style="padding: 16px; text-align: right; font-weight: 600; color: #6b7280; font-size: 12px; text-transform: uppercase; letter-spacing: 0.05em; border-bottom: 2px solid #e5e7eb;">Livrable</th>
              </tr>
            </thead>
            <tbody style="border-bottom: 2px solid #f3f4f6;">
      `;

        commande.lignes.forEach((ligne) => {
          const total = ligne.quantite * ligne.prixDAchat;
          tableHTML += `
          <tr style="border-bottom: 1px solid #f3f4f6; background: white;">
            <td style="padding: 16px; font-family: monospace; font-weight: 600; color: #111827; font-size: 14px; white-space: nowrap;">${ligne.reference.cip}</td>
            <td style="padding: 16px; color: #111827; font-weight: 500;">${ligne.reference.libelleReference}</td>
            <td style="padding: 16px; text-align: right; font-weight: 600; color: #111827; font-size: 14px; white-space: nowrap;">${ligne.quantite}</td>
            <td style="padding: 16px; text-align: right; color: #6b7280; font-family: monospace; white-space: nowrap;">${ligne.prixDAchat.toFixed(2)} €</td>
            <td style="padding: 16px; text-align: right; font-weight: bold; color: #111827; font-size: 14px; white-space: nowrap;">${total.toFixed(2)} €</td>
            <td style="padding: 16px; text-align: right; white-space: nowrap;">
              <span style="padding: 4px 12px; border-radius: 9999px; font-size: 12px; font-weight: 600; 
                ${ligne.livrable > 0 ? "color: #166534;" : "color: #6b7280;"}
              ">${ligne.livrable}/${ligne.quantite}</span>
            </td>
          </tr>
        `;
        });

        const total = commande.lignes.reduce(
          (sum, ligne) => sum + ligne.quantite * ligne.prixDAchat,
          0,
        );
        tableHTML += `
            </tbody>
          </table>
        </div>
        <div style="background: #f8fafc !important; padding: 20px !important; border-top: 2px solid #e5e7eb;">
          <div style="display: flex; justify-content: space-between; align-items: center; font-size: 20px; font-weight: bold;">
            <span style="color: #111827;">Total :</span>
            <span style="color: #10b981;">${total.toFixed(2)} €</span>
          </div>
        </div>
      `;

        tableDiv.innerHTML = tableHTML;
        printContainer.appendChild(tableDiv);
      }

      document.body.appendChild(printContainer);

      const canvas = await html2canvas(printContainer, {
        scale: 2,
        useCORS: true,
        allowTaint: true,
        backgroundColor: "#ffffff",
        width: 750,
        height: printContainer.scrollHeight,
        logging: false,
      });

      const imgData = canvas.toDataURL("image/png");
      const pdf = new jsPDF("p", "mm", "a4");
      const imgWidth = 190;
      const pageHeight = 277;
      const imgHeight = (canvas.height * imgWidth) / canvas.width;
      let heightLeft = imgHeight;

      pdf.addImage(imgData, "PNG", 10, 10, imgWidth, imgHeight);
      heightLeft -= pageHeight;

      while (heightLeft >= 0) {
        pdf.addPage();
        pdf.addImage(
          imgData,
          "PNG",
          10,
          Math.max(0, 267 - heightLeft),
          imgWidth,
          imgHeight,
        );
        heightLeft -= pageHeight;
      }

      document.body.removeChild(printContainer);
      pdf.save(
        `commande_${commande.ncommande}_${new Date().toISOString().slice(0, 10)}.pdf`,
      );
    } catch (err) {
      console.error("PDF error:", err);
      setError(err.message);
    } finally {
      setDownloadingPDF(false);
    }
  };

  useEffect(() => {
    fetchCommande();
  }, [id]);

  const fetchCommande = async () => {
    setLoading(true);
    setError("");
    try {
      console.log(`Fetch commande ${id}...`);
      const response = await fetch(`/api/commandes/${id}`, {
        credentials: "include",
      });

      console.log(`Response status: ${response.status} ${response.statusText}`);

      if (!response.ok) {
        const errorText = await response.text();
        console.error("API Error details:", errorText);
        throw new Error(`Erreur ${response.status}: ${errorText}`);
      }

      const data = await response.json();
      console.log("Commande loaded:", data);
      setCommande(data);
    } catch (err) {
      console.error("Fetch error:", err);
      setError(err.message);
    } finally {
      setLoading(false);
    }
  };

  const handleAddToPanier = async () => {
    if (!commande.nomType) {
      console.warn("Conditions non remplies:", {
        nomType: commande.nomType,
        etat: commande.etat,
      });
      return;
    }

    setUpdating(true);
    try {
      console.log(`Ajout au panier commande ${id}...`);
      const response = await fetch(
        `/api/commandes/panier/fill-from-type/${id}`,
        {
          method: "POST",
          credentials: "include",
          headers: { "Content-Type": "application/json" },
        },
      );

      console.log(`Panier response: ${response.status} ${response.statusText}`);

      if (!response.ok) {
        const errorText = await response.text();
        console.error("Panier API Error:", errorText);
        throw new Error(
          `Erreur ajout panier (${response.status}): ${errorText}`,
        );
      }

      console.log("Ajout panier réussi ! Refresh...");
      setShowSuccessPopup(true);
      await fetchCommande();
    } catch (err) {
      console.error("Panier error complet:", err);
      setError(err.message);
    } finally {
      setUpdating(false);
    }
  };

  const handleConvertToType = async () => {
    if (!nomType.trim()) {
      setTypeError("Le nom du type est requis");
      return;
    }

    setUpdating(true);
    try {
      console.log(`Conversion type commande ${id}: "${nomType}"`);
      const response = await fetch(`/api/commandes/${id}/type`, {
        method: "PUT",
        credentials: "include",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ nomType: nomType.trim() }),
      });

      console.log(`Type response: ${response.status} ${response.statusText}`);

      if (!response.ok) {
        const errorText = await response.text();
        console.error("Type API Error:", errorText);
        throw new Error(
          `Erreur création type (${response.status}): ${errorText}`,
        );
      }

      console.log("Conversion type réussie !");
      await fetchCommande();
      setShowTypeModal(false);
      setNomType("");
      setTypeError("");

      // Stocker le nom pour la popup et afficher
      setSuccessNomType(nomType.trim());
      setCommandeTypeDone(true);
    } catch (err) {
      console.error("Type conversion error:", err);
      setTypeError(err.message);
    } finally {
      setUpdating(false);
    }
  };

  if (loading) {
    return (
      <div className={`min-h-screen ${styles.paddingY}`}>
        <div className="flex items-center justify-center py-20">
          <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-green-pigment"></div>
        </div>
      </div>
    );
  }

  if (error || !commande) {
    return (
      <div className={`min-h-screen ${styles.paddingY}`}>
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="bg-red-50 border border-red-200 rounded-2xl p-6 mb-8">
            <p className="text-red-800 font-medium">
              {error || "Commande introuvable"}
            </p>
            <button
              onClick={() => fetchCommande()}
              className="mt-2 text-green-pigment hover:underline"
            >
              Réessayer
            </button>
          </div>
          <Link
            to="/commandes"
            className="inline-flex items-center px-6 py-3 bg-green-pigment text-white rounded-xl font-semibold hover:shadow-xl transition-all"
          >
            ← Retour commandes
          </Link>
        </div>
      </div>
    );
  }

  const isTypeCommande = !!commande.nomType;
  const isStandardCommande = !isTypeCommande;

  return (
    <>
      <div className={`min-h-screen ${styles.paddingY}`}>
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          {/* Header */}
          <div className="mb-8">
            <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
              <div>
                <Link
                  to="/commandes"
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
                  Retour commandes
                </Link>
                <h1 className="text-2xl font-bold text-gray-900">
                  Commande #{commande.ncommande}
                </h1>
              </div>
              <div className="flex gap-3 flex-wrap">
                {isTypeCommande && (
                  <button
                    onClick={handleAddToPanier}
                    className="px-6 py-2 bg-green-pigment hover:cursor-pointer rounded-full text-white font-semibold text-sm shadow-lg hover:shadow-xl hover:bg-shamrock-green transition-all disabled:opacity-70 disabled:cursor-not-allowed flex items-center gap-2"
                  >
                    {updating ? (
                      <>
                        <div className="w-4 h-4 border-2 border-white border-t-transparent rounded-full animate-spin"></div>
                        Ajout...
                      </>
                    ) : (
                      "Ajouter au panier"
                    )}
                  </button>
                )}
                {isStandardCommande && (
                  <button
                    onClick={() => setShowTypeModal(true)}
                    className="px-6 py-2 bg-blue-jeans hover:bg-blue-400 hover:cursor-pointer rounded-full text-white font-semibold text-sm shadow-lg hover:shadow-xl transition-all disabled:opacity-70 disabled:cursor-not-allowed"
                  >
                    Convertir en type
                  </button>
                )}
              </div>
            </div>
          </div>

          {/* Infos principales */}
          <div className="bg-white rounded-3xl shadow-xl overflow-hidden mb-8">
            <div className="px-6 border-b border-gray-200">
              <div className="flex flex-col lg:flex-row lg:items-start lg:gap-8">
                <div className="flex-1">
                  <div className="grid grid-cols-1 md:grid-cols-2 gap-6 mb-6">
                    <div className="bg-gray-50 rounded-2xl p-6">
                      <p className="text-sm font-medium text-gray-600 mb-2">
                        Date
                      </p>
                      <p className="font-semibold text-sm">
                        {new Date(commande.dateCommande).toLocaleDateString(
                          "fr-FR",
                          {
                            weekday: "long",
                            year: "numeric",
                            month: "long",
                            day: "numeric",
                          },
                        )}
                      </p>
                    </div>
                    <div className="bg-linear-to-r from-blue-50 to-indigo-50 rounded-2xl p-6">
                      <p className="text-sm font-medium text-gray-600 mb-2">
                        Type
                      </p>
                      {isTypeCommande ? (
                        <span className="font-semibold text-sm">
                          {commande.nomType}
                        </span>
                      ) : (
                        <span className="font-semibold text-sm text-gray-500">
                          Standard
                        </span>
                      )}
                    </div>
                  </div>
                </div>

                <div className="w-full lg:w-80 space-y-4 mt-6 lg:mt-0">
                  <span
                    className={`flex justify-center py-2 rounded-full text-sm font-semibold border w-full text-center ${
                      ETAT_BADGES[commande.etat] ||
                      "bg-gray-100 text-gray-800 border-gray-200"
                    }`}
                  >
                    {commande.etat.replace("_", " ").toLowerCase()}
                  </span>

                  {/* <Link
                    to={`/commande-type/${commande.ncommande}/pdf`}
                    className="w-full block text-center px-6 py-3 bg-green-pigment text-white rounded-xl font-semibold text-sm shadow-lg hover:shadow-xl hover:bg-shamrock-green transition-all"
                  >
                    Télécharger PDF
                  </Link> */}
                  <button
                    onClick={handleDownloadPDF}
                    className="w-full hover:cursor-pointer text-center px-6 py-3 bg-green-pigment text-white rounded-xl font-semibold text-sm shadow-lg hover:shadow-xl hover:bg-shamrock-green transition-all disabled:opacity-70 disabled:cursor-not-allowed flex items-center justify-center gap-2"
                  >
                    {downloadingPDF ? (
                      <>
                        <div className="w-4 h-4 border-2 border-white border-t-transparent rounded-full animate-spin"></div>
                        Génération PDF...
                      </>
                    ) : (
                      "Télécharger PDF"
                    )}
                  </button>
                </div>
              </div>
            </div>
          </div>

          {/* Lignes commande */}
          {commande.lignes && commande.lignes.length > 0 ? (
            <div className="bg-white rounded-3xl shadow-xl overflow-hidden">
              <div className="p-8 border-b border-gray-200">
                <h2 className="text-lg font-bold text-gray-900 flex items-center gap-3">
                  Détails de la commande
                </h2>
              </div>

              <div className="overflow-x-auto">
                <table className="w-full">
                  <thead className="bg-gray-50">
                    <tr>
                      <th className="px-6 py-4 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                        Référence
                      </th>
                      <th className="px-6 py-4 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                        Description
                      </th>
                      <th className="px-6 py-4 text-right text-xs font-semibold text-gray-600 uppercase tracking-wider">
                        Qté
                      </th>
                      <th className="px-6 py-4 text-right text-xs font-semibold text-gray-600 uppercase tracking-wider">
                        Prix unitaire
                      </th>
                      <th className="px-6 py-4 text-right text-xs font-semibold text-gray-600 uppercase tracking-wider">
                        Total
                      </th>
                      <th className="px-6 py-4 text-right text-xs font-semibold text-gray-600 uppercase tracking-wider">
                        Livrable
                      </th>
                    </tr>
                  </thead>
                  <tbody className="divide-y divide-gray-200">
                    {commande.lignes.map((ligne) => {
                      const total = ligne.quantite * ligne.prixDAchat;
                      return (
                        <tr
                          key={ligne.idLigneCommande}
                          className="hover:bg-gray-50 transition-colors"
                        >
                          <td className="px-6 py-4 whitespace-nowrap">
                            <div className="font-mono text-sm font-semibold text-gray-900">
                              {ligne.reference.cip}
                            </div>
                          </td>
                          <td className="px-6 py-4">
                            <div className="text-sm font-medium text-gray-900">
                              {ligne.reference.libelleReference}
                            </div>
                          </td>
                          <td className="px-6 py-4 whitespace-nowrap text-right">
                            <span className="font-semibold text-sm text-gray-900">
                              {ligne.quantite}
                            </span>
                          </td>
                          <td className="px-6 py-4 whitespace-nowrap text-right">
                            <span className="text-sm font-mono text-gray-700">
                              {ligne.prixDAchat.toFixed(2)} €
                            </span>
                          </td>
                          <td className="px-6 py-4 whitespace-nowrap text-right">
                            <span className="font-bold text-sm text-gray-900">
                              {total.toFixed(2)} €
                            </span>
                          </td>
                          <td className="px-6 py-4 whitespace-nowrap text-right">
                            <span
                              className={`px-3 py-1 rounded-full text-xs font-semibold ${
                                ligne.livrable > 0
                                  ? "bg-green-100 text-green-800"
                                  : "bg-gray-100 text-gray-800"
                              }`}
                            >
                              {ligne.livrable}/{ligne.quantite}
                            </span>
                          </td>
                        </tr>
                      );
                    })}
                  </tbody>
                </table>
              </div>

              <div className="bg-gray-50 p-6 border-t border-gray-200">
                <div className="flex justify-between items-center">
                  <span className="text-lg font-bold text-gray-900">
                    Total :
                  </span>
                  <span className="text-lg font-bold text-green-pigment">
                    {commande.lignes
                      .reduce(
                        (sum, ligne) => sum + ligne.quantite * ligne.prixDAchat,
                        0,
                      )
                      .toFixed(2)}{" "}
                    €
                  </span>
                </div>
              </div>
            </div>
          ) : (
            <div className="text-center py-20 bg-gray-50 rounded-2xl">
              <div className="w-24 h-24 mx-auto mb-6 bg-gray-200 rounded-full flex items-center justify-center">
                <svg
                  className="w-12 h-12 text-gray-400"
                  fill="none"
                  stroke="currentColor"
                  viewBox="0 0 24 24"
                >
                  <path
                    strokeLinecap="round"
                    strokeLinejoin="round"
                    strokeWidth={1}
                    d="M9 12l2 2 4-4M7.835 4.697a3.42 3.42 0 001.946-.806 3.42 3.42 0 014.438 0 3.42 3.42 0 001.946.806 3.42 3.42 0 013.138 3.138 3.42 3.42 0 00.806 1.946 3.42 3.42 0 010 4.438 3.42 3.42 0 00-.806 1.946 3.42 3.42 0 01-3.138 3.138 3.42 3.42 0 00-1.946.806 3.42 3.42 0 01-4.438 0 3.42 3.42 0 00-1.946-.806 3.42 3.42 0 01-3.138-3.138 3.42 3.42 0 00-.806-1.946 3.42 3.42 0 010-4.438 3.42 3.42 0 00.806-1.946 3.42 3.42 0 013.138-3.138z"
                  />
                </svg>
              </div>
              <h3 className="text-xl font-semibold text-gray-900 mb-2">
                Aucune ligne
              </h3>
              <p className="text-gray-600 mb-6">
                Cette commande ne contient aucune référence pour le moment.
              </p>
            </div>
          )}
        </div>
      </div>

      {commandeTypeDone && (
        <SuccessPopup
          showSuccessPopup={commandeTypeDone}
          setShowSuccessPopup={setCommandeTypeDone}
          message={"Type de commande créé avec succès !"}
        />
      )}

      {showSuccessPopup && (
        <SuccessPopup
          showSuccessPopup={showSuccessPopup}
          setShowSuccessPopup={setShowSuccessPopup}
          message={"Commande Type ajoutée au panier !"}
        />
      )}

      {/* Modal conversion en type commande */}
      {showTypeModal && (
        <div className="fixed inset-0 bg-black/50 backdrop-blur-sm flex items-center justify-center z-50 p-4">
          <div className="bg-white rounded-3xl p-8 w-full max-w-md shadow-2xl max-h-[90vh] overflow-y-auto">
            {/* Header avec icône */}
            <div className="flex items-start gap-3 mb-6">
              <div className="w-12 h-12 bg-blue-jeans/20 rounded-2xl flex items-center justify-center shrink-0 mt-0.5">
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
                    d="M12 6v6m0 0v6m0-6h6m-6 0H6"
                  />
                </svg>
              </div>
              <div>
                <h2 className="text-lg font-bold text-gray-900">
                  Convertir en type
                </h2>
                <p className="text-gray-600 text-sm">
                  Créez un modèle réutilisable
                </p>
              </div>
            </div>

            {/* Description */}
            <p className="text-gray-700 mb-6 text-sm leading-relaxed">
              Donnez un nom unique à cette commande pour pouvoir la réutiliser
              comme modèle lors de futures commandes.
            </p>

            {/* Formulaire */}
            <div className="space-y-4 mb-6">
              <div>
                <label className="block text-sm font-medium text-gray-700 mb-2">
                  Nom du type *
                </label>
                <input
                  type="text"
                  value={nomType}
                  onChange={(e) => setNomType(e.target.value)}
                  className="w-full px-4 py-2 text-sm border-gray-300 rounded-2xl focus:ring-none focus:outline-0 border-2 focus:border-blue-jeans transition-all shadow-sm"
                  placeholder="Ex: COMMANDE_Pharma_Hiver_2026"
                  maxLength={50}
                  disabled={updating}
                />
                {typeError && (
                  <p className="mt-2 text-sm text-red-600 flex items-center gap-1">
                    <svg
                      className="w-4 h-4"
                      fill="currentColor"
                      viewBox="0 0 20 20"
                    >
                      <path
                        fillRule="evenodd"
                        d="M18 10a8 8 0 11-16 0 8 8 0 0116 0zm-7 4a1 1 0 11-2 0 1 1 0 012 0zm-1-9a1 1 0 00-1 1v4a1 1 0 102 0V6a1 1 0 00-1-1z"
                        clipRule="evenodd"
                      />
                    </svg>
                    {typeError}
                  </p>
                )}
                <p className="text-xs text-gray-500 mt-1">
                  {nomType.length}/50 caractères
                </p>
              </div>
            </div>

            {/* Boutons footer */}
            <div className="flex gap-3 pt-4 border-t border-gray-200">
              <button
                onClick={() => {
                  setShowTypeModal(false);
                  setNomType("");
                  setTypeError("");
                }}
                disabled={updating}
                className="flex-1 px-6 py-2 text-sm rounded-2xl border-2 border-gray-200 text-gray-700 font-semibold hover:bg-gray-50 hover:border-gray-300 transition-all hover:cursor-pointer shadow-sm disabled:opacity-50"
              >
                Annuler
              </button>
              <button
                onClick={handleConvertToType}
                disabled={!nomType.trim()}
                className="flex-1 px-6 py-2 text-sm rounded-2xl bg-blue-jeans text-white font-semibold hover:bg-blue-400 active:scale-[0.98] transition-all shadow-lg hover:cursor-pointer disabled:opacity-50 disabled:cursor-not-allowed flex items-center justify-center gap-2"
              >
                {updating ? (
                  <>
                    <div className="w-4 h-4 border-2 border-white border-t-transparent rounded-full animate-spin"></div>
                    Conversion...
                  </>
                ) : (
                  "Convertir en type"
                )}
              </button>
            </div>
          </div>
        </div>
      )}
    </>
  );
}
