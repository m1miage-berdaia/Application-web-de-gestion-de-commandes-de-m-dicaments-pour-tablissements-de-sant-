import { styles } from "../styles";
import { commandes } from "../constants/commandeEmploye.js";

const Etablissement = () => {

    return (
        <div className={`min-h-screen max-w-7xl mx-auto ${styles.paddingY}`}>
            <div className="overflow-x-auto">
                <table className="min-w-full table-auto border border-gray-300">
                    <thead className="bg-gray-100">
                    <tr>
                        <th className="border border-gray-300 px-4 py-2">Employé</th>
                        <th className="border border-gray-300 px-4 py-2">Date</th>
                        <th className="border border-gray-300 px-4 py-2">Montant (€)</th>
                        <th className="border border-gray-300 px-4 py-2">Statut</th>
                    </tr>
                    </thead>
                    <tbody>
                    {commandes.map((cmd) => (
                        <tr key={cmd.id} className="hover:bg-gray-50">
                            <td className="border border-gray-300 px-4 py-2">
                                {cmd.employe}
                            </td>
                            <td className="border border-gray-300 px-4 py-2">
                                {cmd.date}
                            </td>
                            <td className="border border-gray-300 px-4 py-2">
                                {cmd.montant}
                            </td>
                            <td className="border border-gray-300 px-4 py-2">
                                {cmd.statut}
                            </td>
                        </tr>
                    ))}
                    </tbody>
                </table>
            </div>
        </div>
    );
};

export default Etablissement;
