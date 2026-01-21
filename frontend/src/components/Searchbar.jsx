import { useState } from "react";
import searchIcon from "../assets/search.svg";
import searchIconHover from "../assets/search_hover.svg";


export const SearchBar = ({ onSearch }) => {
    const [query, setQuery] = useState("");
    const [generiqueOnly, setGeneriqueOnly] = useState(false);
    const [isHovering, setIsHovering] = useState(false);

    const handleQueryChange = (e) => {
        setQuery(e.target.value);
    };

    const handleCheckboxChange = (e) => {
        setGeneriqueOnly(e.target.checked);
    };

    const handleSearchClick = () => {
        onSearch(query, generiqueOnly);
    };

    return (
        <div className="w-full max-w-xl mx-auto flex flex-row gap-7 mb-7 text-[15px]">
            <div className="flex items-center grow border border-gray-300 rounded-full focus-within:ring focus-within:ring-green-pigment pl-4 pr-0">
                <input
                    type="text"
                    placeholder="Rechercher par nom ou fabricant..."
                    value={query}
                    onChange={handleQueryChange}
                    className="grow p-2 rounded-l-lg focus:outline-none"
                    onKeyDown={e => {
                        if(e.key === 'Enter') handleSearchClick();
                    }}
                />
                <button
                    type="button"
                    className="p-3 hover:bg-green-pigment hover:cursor-pointer transition rounded-full"
                    aria-label="Rechercher"
                    onClick={handleSearchClick}
                    onMouseEnter={() => setIsHovering(true)}
                    onMouseLeave={() => setIsHovering(false)}

                >
                    <img
                        src={isHovering ? searchIconHover : searchIcon}
                        alt="Icône recherche"
                        className="w-4.5 y-full"
                    />
                </button>
            </div>
            <label className="inline-flex items-center space-x-2">
                <input
                    type="checkbox"
                    checked={generiqueOnly}
                    onChange={handleCheckboxChange}
                    className="form-checkbox h-5 w-5 checked:bg-green-pigment hover:cursor-pointer"
                />
                <span>Générique</span>
            </label>
        </div>

    );
};
