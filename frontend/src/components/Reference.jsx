

export const Reference = ({ nom, forme, prix, image }) => {


    return (
        <div className="max-w-xl w-full h-full min-h-[20vw] flex flex-col bg-white rounded-lg shadow p-4 items-center justify-between">
            <img
                src={image}
                alt={nom}
                className="w-[120px] h-full object-contain"
            />
            <div className="w-full text-left mb-2 mt-2">
                <h2 className="font-semibold">
                    {nom}
                </h2>
                <p className="text-black/70">{forme}</p>
            </div>
            <div className="w-full flex items-center justify-between mb-4">
        <span className="text-[14px] font-semibold ml-auto text-cerulean-crayola">
          € {prix} EUR
        </span>
            </div>
            <button
                className="text-[15px] border-1 flex justify-center items-center hover:cursor-pointer bg-white border-green-pigment text-green-pigment hover:bg-green-pigment hover:text-white font-normal hover:font-semibold px-20 py-1 rounded-lg transition-all duration-200 w-1/2 active:bg-blue-600 active:border-blue-600 whitespace-nowrap"
                onClick={(e) => {
                    e.stopPropagation();
                    // TODO: Ajouter la logique pour ajouter au panier
                    alert('Ajouté au panier !');
                }}
            >Ajouter Panier
            </button>
        </div>
    );
};
