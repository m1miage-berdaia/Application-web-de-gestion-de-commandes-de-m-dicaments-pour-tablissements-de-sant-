import { styles } from "../styles";
import { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";

const Profile = () => {
  const navigate = useNavigate();
  const [employe, setEmploye] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [isEditing, setIsEditing] = useState(false);
  const [editedData, setEditedData] = useState({});

  useEffect(() => {
    const fetchEmploye = async () => {
      try {
        const response = await fetch("http://localhost:8080/api/employee/profile", {
          headers: {
            "Content-Type": "application/json",
          },
          credentials: "include",
        });

        if (!response.ok) {
          throw new Error(`Erreur ${response.status}: ${response.statusText}`);
        }

        const data = await response.json();
        setEmploye(data);
      } catch (err) {
        console.error("Erreur:", err);
        console.warn("Utilisation de données mock pour le test");
        setEmploye({
          prenomEmploye: "Jean",
          nomEmploye: "Dupont",
          email: "jean.dupont@exemple.com",
          telephone: 612345678,
          etablissement: {
            N_SIRET: "12345678901234",
            nomEtablissement: "Hôpital Central",
            adresse: "123 Rue de la Santé, 75000 Paris",
            typeEtablissement: "HOPITAL"
          }
        });
      } finally {
        setLoading(false);
      }
    };

    fetchEmploye();
  }, []);

  const handleEditToggle = () => {
    if (isEditing) {
      setEditedData({});
    } else {
      setEditedData({
        prenomEmploye: employe.prenomEmploye,
        nomEmploye: employe.nomEmploye,
        email: employe.email,
        telephone: employe.telephone,
      });
    }
    setIsEditing(!isEditing);
  };

  const handleInputChange = (field, value) => {
    setEditedData((prev) => ({
      ...prev,
      [field]: value,
    }));
  };

  const handleSaveChanges = async () => {
    try {
      const response = await fetch("http://localhost:8080/api/employee/update", {
        method: "PUT",
        headers: {
          "Content-Type": "application/json",
        },
        credentials: "include",
        body: JSON.stringify(editedData),
      });

      if (!response.ok) {
        throw new Error("Erreur lors de la mise à jour");
      }

      setEmploye({
        ...employe,
        ...editedData,
      });
      setIsEditing(false);
      alert("Informations mises à jour avec succès!");
    } catch (err) {
      console.error("Erreur:", err);
      alert("Erreur lors de la mise à jour des informations");
    }
  };

  if (loading) {
    return (
      <div className={`min-h-screen max-w-7xl mx-auto ${styles.paddingY}`}>
        <p className="text-center text-xl">Chargement...</p>
      </div>
    );
  }

  if (error) {
    return (
      <div className={`min-h-screen max-w-7xl mx-auto ${styles.paddingY}`}>
        <p className="text-center text-xl text-red-500">Erreur: {error}</p>
      </div>
    );
  }

  if (!employe) {
    return (
      <div className={`min-h-screen max-w-7xl mx-auto ${styles.paddingY}`}>
        <p className="text-center text-xl">Aucune donnée disponible</p>
      </div>
    );
  }

  return (
    <div className={`min-h-screen max-w-7xl mx-auto ${styles.paddingY}`}>
      <div className="bg-white rounded-lg border border-black/10 shadow-md p-8">
        {/* En-tête du profil */}
        <div className="border-b border-black/10 pb-6 mb-8 flex justify-between items-center">
          <h1 className="text-3xl font-bold text-gray-900">Mon Profil</h1>
          <button
            onClick={() => navigate("/commande-type")}
            className="bg-green-pigment hover:bg-dark-pastel-green text-white font-semibold py-2 px-6 rounded-lg transition-all"
          >
            Mes Commandes Types
          </button>
        </div>

        {/* Contenu */}
        <div className="grid grid-cols-1 md:grid-cols-3 gap-0">
          {/* Section Informations Personnelles */}
          <div className="md:col-span-2 md:pr-6">
            <h2 className="text-xl font-bold text-gray-800 mb-6">
              Informations Personnelles
            </h2>
            <div className="space-y-5">
              {/* Prénom */}
              <div>
                <label className="block text-sm font-medium text-gray-700 mb-2">Prénom</label>
                {isEditing ? (
                  <input
                    type="text"
                    value={editedData.prenomEmploye || ""}
                    onChange={(e) =>
                      handleInputChange("prenomEmploye", e.target.value)
                    }
                    className="w-full px-4 py-2 border-2 border-gray-300 rounded-lg outline-none focus:border-green-pigment transition-all"
                  />
                ) : (
                  <p className="text-gray-900 font-medium">
                    {employe.prenomEmploye}
                  </p>
                )}
              </div>

              {/* Nom */}
              <div>
                <label className="block text-sm font-medium text-gray-700 mb-2">Nom</label>
                {isEditing ? (
                  <input
                    type="text"
                    value={editedData.nomEmploye || ""}
                    onChange={(e) =>
                      handleInputChange("nomEmploye", e.target.value)
                    }
                    className="w-full px-4 py-2 border-2 border-gray-300 rounded-lg outline-none focus:border-green-pigment transition-all"
                  />
                ) : (
                  <p className="text-gray-900 font-medium">
                    {employe.nomEmploye}
                  </p>
                )}
              </div>

              {/* Email */}
              <div>
                <label className="block text-sm font-medium text-gray-700 mb-2">Email</label>
                {isEditing ? (
                  <input
                    type="email"
                    value={editedData.email || ""}
                    onChange={(e) =>
                      handleInputChange("email", e.target.value)
                    }
                    className="w-full px-4 py-2 border-2 border-gray-300 rounded-lg outline-none focus:border-green-pigment transition-all"
                  />
                ) : (
                  <p className="text-gray-900 font-medium">
                    {employe.email}
                  </p>
                )}
              </div>

              {/* Téléphone */}
              <div>
                <label className="block text-sm font-medium text-gray-700 mb-2">Téléphone</label>
                {isEditing ? (
                  <input
                    type="text"
                    value={editedData.telephone || ""}
                    onChange={(e) =>
                      handleInputChange("telephone", e.target.value)
                    }
                    className="w-full px-4 py-2 border-2 border-gray-300 rounded-lg outline-none focus:border-green-pigment transition-all"
                  />
                ) : (
                  <p className="text-gray-900 font-medium">
                    {employe.telephone}
                  </p>
                )}
              </div>

              {/* Boutons d'action */}
              <div className="mt-8 flex gap-3 pt-6 border-t border-black/10">
                {!isEditing ? (
                  <button
                    onClick={handleEditToggle}
                    className="bg-green-pigment hover:bg-dark-pastel-green text-white font-semibold py-2 px-6 rounded-lg transition-all"
                  >
                    Modifier
                  </button>
                ) : (
                  <>
                    <button
                      onClick={handleSaveChanges}
                      className="bg-green-pigment hover:bg-dark-pastel-green text-white font-semibold py-2 px-6 rounded-lg transition-all"
                    >
                      Enregistrer
                    </button>
                    <button
                      onClick={handleEditToggle}
                      className="bg-gray-500 hover:bg-gray-600 text-white font-semibold py-2 px-6 rounded-lg transition-all"
                    >
                      Annuler
                    </button>
                  </>
                )}
              </div>
            </div>
          </div>

          {/* Section Établissement */}
          <div>
            <h2 className="text-xl font-bold text-gray-800 mb-6">
              Établissement
            </h2>
            {employe.etablissement ? (
              <div className="bg-gray-50 rounded-lg border border-black/10 p-5 space-y-4">
                <div>
                  <p className="text-sm text-gray-600 font-medium">SIRET</p>
                  <p className="text-gray-900 font-medium break-all font-mono text-sm">
                    {employe.etablissement.N_SIRET}
                  </p>
                </div>

                <div className="border-t border-black/10 pt-4">
                  <p className="text-sm text-gray-600 font-medium">Nom</p>
                  <p className="text-gray-900 font-medium">
                    {employe.etablissement.nomEtablissement}
                  </p>
                </div>

                <div className="border-t border-black/10 pt-4">
                  <p className="text-sm text-gray-600 font-medium">Adresse</p>
                  <p className="text-gray-900 font-medium text-sm">
                    {employe.etablissement.adresse}
                  </p>
                </div>

                <div className="border-t border-black/10 pt-4">
                  <p className="text-sm text-gray-600 font-medium">Type</p>
                  <p className="text-gray-900 font-medium text-sm">
                    {employe.etablissement.typeEtablissement}
                  </p>
                </div>
              </div>
            ) : (
              <p className="text-gray-500">Aucun établissement assigné</p>
            )}
          </div>
        </div>
      </div>
    </div>
  );
};

export default Profile;
