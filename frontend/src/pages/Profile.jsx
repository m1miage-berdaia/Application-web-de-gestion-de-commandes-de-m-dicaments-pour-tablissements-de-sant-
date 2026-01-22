import { em } from "framer-motion/client";
import { styles } from "../styles";
import { useState, useEffect } from "react";

const Profile = ({ user, loading, setUser }) => {
  // Ajout de setUser en prop
  const [isEditing, setIsEditing] = useState(false);
  const [editedData, setEditedData] = useState({});
  const [saveLoading, setSaveLoading] = useState(false); // Loading pour le save

  useEffect(() => {
    console.log("User : ", user);
  }, [user]);

  const toggleEdit = () => {
    if (!isEditing) {
      setEditedData({
        prenom: user.prenom || "",
        nom: user.nom || "",
        telephone: user.telephone || "",
        email: user.email || "",
      });
    }
    setIsEditing(!isEditing);
  };

  const handleChange = (field, value) => {
    setEditedData((prev) => ({ ...prev, [field]: value }));
  };

  const saveChanges = async () => {
    setSaveLoading(true);
    try {
      const response = await fetch("/api/employes/me", {
        method: "PATCH",
        credentials: "include",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({
          nom: editedData.nom,
          prenom: editedData.prenom,
          telephone: editedData.telephone
            ? parseInt(editedData.telephone)
            : null,
        }),
      });

      if (!response.ok) {
        const errorData = await response.json();
        throw new Error(errorData.message || "Erreur mise à jour");
      }

      // Refresh user data
      const updatedUser = await response.json();
      setUser(updatedUser); // Mise à jour via prop
      setIsEditing(false);
      console.log("Profil mis à jour");
    } catch (error) {
      console.error("Erreur update:", error);
      alert(`Erreur lors de la mise à jour: ${error.message}`);
    } finally {
      setSaveLoading(false);
    }
  };

  return (
    <div className={`min-h-screen max-w-7xl mx-auto ${styles.paddingY}`}>
      {loading ? (
        <p>Loading .... </p>
      ) : (
        <div className="bg-white rounded-2xl shadow-xl p-6 max-w-4xl mx-auto">
          {/* Header */}
          <div className="flex justify-between items-start mb-8 pb-6 border-b border-gray-200">
            <div>
              <h1 className="text-2xl font-bold text-gray-900">Mon profil</h1>
              <p className="text-gray-600 mt-1">
                Gérez vos informations personnelles
              </p>
            </div>
          </div>

          <div className="grid grid-cols-1 lg:grid-cols-3 gap-8">
            {/* Infos personnelles */}
            <div className="lg:col-span-2 space-y-6">
              <div>
                <h2 className="text-xl font-bold text-gray-800 mb-6 flex items-center gap-2">
                  Informations personnelles
                </h2>

                {[
                  { label: "Prénom", key: "prenom", type: "text" },
                  { label: "Nom", key: "nom", type: "text" },
                  { label: "Email", key: "email", type: "email" },
                  { label: "Téléphone", key: "telephone", type: "tel" },
                ].map((field) => (
                  <div
                    key={field.key}
                    className="flex items-center justify-between mt-3"
                  >
                    <label className="block text-sm font-medium text-gray-700 w-32">
                      {field.label}
                    </label>
                    {isEditing ? (
                      <input
                        type={field.type}
                        value={editedData[field.key] || ""}
                        onChange={(e) =>
                          handleChange(field.key, e.target.value)
                        }
                        disabled={saveLoading}
                        className="flex-1 ml-8 px-4 py-2 text-sm border border-gray-300 rounded-lg focus:ring-2 focus:ring-green-pigment focus:border-transparent transition-all disabled:opacity-50 disabled:cursor-not-allowed"
                      />
                    ) : (
                      <p className="text-gray-900 font-medium ml-8 flex-1 text-sm">
                        {user[field.key] || "Non renseigné"}
                      </p>
                    )}
                  </div>
                ))}
              </div>
            </div>

            {/* Sidebar Établissement */}
            <div className="space-y-6">
              <div>
                <h2 className="text-xl font-bold text-gray-800 mb-4 flex items-center gap-2">
                  Établissement
                </h2>

                {user.etablissement ? (
                  <div className="bg-gradient-to-br from-blue-50 to-indigo-50 rounded-2xl p-6 border border-blue-100 shadow-inner">
                    <div className="space-y-3">
                      <div>
                        <p className="text-xs text-cerulean-crayola font-semibold uppercase tracking-wide">
                          SIRET
                        </p>
                        <p className="font-mono text-sm py-1 rounded-full">
                          {user.etablissement.siret}
                        </p>
                      </div>

                      <div>
                        <p className="text-xs text-gray-500 uppercase">Nom</p>
                        <p className="text-gray-900">
                          {user.etablissement.nom}
                        </p>
                      </div>

                      <div>
                        <p className="text-xs text-gray-500 uppercase">
                          Adresse
                        </p>
                        <p className="text-sm text-gray-700">
                          {user.etablissement.adresse}
                        </p>
                      </div>

                      <div className="flex items-center gap-2">
                        <div className="w-2 h-2 bg-green-500 rounded-full"></div>
                        <span className="text-xs font-medium text-green-700">
                          {user.etablissement.type}
                        </span>
                      </div>
                    </div>
                  </div>
                ) : (
                  <div className="bg-yellow-50 border-2 border-dashed border-yellow-300 rounded-2xl p-6 text-center">
                    <p className="text-yellow-800 font-medium">
                      Aucun établissement assigné
                    </p>
                  </div>
                )}
              </div>
            </div>
          </div>

          <div className="flex gap-3 mt-8">
            {!isEditing ? (
              <button
                onClick={toggleEdit}
                disabled={loading}
                className="px-8 py-2 rounded-full bg-green-pigment text-white text-sm font-semibold hover:bg-shamrock-green active:scale-95 transition-all shadow-lg disabled:opacity-50 disabled:cursor-not-allowed"
              >
                Modifier
              </button>
            ) : (
              <>
                <button
                  onClick={saveChanges}
                  disabled={saveLoading}
                  className="px-8 py-2 rounded-full w-[200px] bg-green-pigment text-white text-sm font-semibold hover:bg-shamrock-green active:scale-95 transition-all shadow-lg disabled:opacity-50 disabled:cursor-not-allowed"
                >
                  {saveLoading ? "Sauvegarde..." : "Enregistrer"}
                </button>
                <button
                  onClick={toggleEdit}
                  disabled={saveLoading}
                  className="px-8 py-2 rounded-full bg-gray-500 text-white text-sm font-semibold hover:bg-gray-600 active:scale-95 transition-all shadow-lg disabled:opacity-50 disabled:cursor-not-allowed"
                >
                  Annuler
                </button>
              </>
            )}
          </div>
        </div>
      )}
    </div>
  );
};

export default Profile;
