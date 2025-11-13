import { useState } from "react";
import { references } from "../constants/references";
import { Reference } from "../components/Reference";
import { SearchBar } from "../components/SearchBar";
import { styles } from "../styles.js";

export default function Catalogue() {
    const [filteredReferences, setFilteredReferences] = useState(references);
    const [currentPage, setCurrentPage] = useState(1);
    const itemsPerPage = 10;

    // Filtre à chaque recherche
    const handleFilter = (query, generiqueOnly) => {
        const filtered = references.filter((ref) => {
            const matchesQuery =
                ref.nom.toLowerCase().includes(query.toLowerCase()) ||
                ref.fabricant.toLowerCase().includes(query.toLowerCase());
            const matchesGenerique = generiqueOnly ? ref.generique === true : true;
            return matchesQuery && matchesGenerique;
        });
        setFilteredReferences(filtered);
        setCurrentPage(1);
    };

    const lastIndex = currentPage * itemsPerPage;
    const firstIndex = lastIndex - itemsPerPage;
    const currentReferences = filteredReferences.slice(firstIndex, lastIndex);


    const totalPages = Math.ceil(filteredReferences.length / itemsPerPage);


    const renderPagination = () => (
        <div className="flex justify-center my-4 gap-2">
            <button
                onClick={() => setCurrentPage(p => Math.max(1, p - 1))}
                disabled={currentPage === 1}
                className="px-3 py-1 border rounded-md disabled:opacity-40"
            >Précédent</button>
            {[...Array(totalPages)].map((_, i) => (
                <button
                    key={i}
                    onClick={() => setCurrentPage(i + 1)}
                    className={`px-3 py-1 border rounded-md ${currentPage === i + 1 ? 'bg-green-pigment text-white font-bold' : ''}`}
                >{i + 1}</button>
            ))}
            <button
                onClick={() => setCurrentPage(p => Math.min(totalPages, p + 1))}
                disabled={currentPage === totalPages}
                className="px-3 py-1 border rounded-md disabled:opacity-40"
            >Suivant</button>
        </div>
    );

    return (
        <div className={`min-h-screen max-w-7xl mx-auto ${styles.paddingY}`}>
            <SearchBar onSearch={handleFilter} />
            <div className="w-full grid gap-4 grid-cols-1 sm:grid-cols-2 md:grid-cols-3 lg:grid-cols-4 xl:grid-cols-5 px-4">
                {currentReferences.map((ref, i) => (
                    <Reference
                        key={i}
                        nom={ref.nom}
                        forme={ref.forme}
                        prix={ref.prix}
                        image={ref.image}
                    />
                ))}
            </div>
            {renderPagination()}
        </div>
    );
}
