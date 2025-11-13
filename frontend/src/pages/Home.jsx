import { styles } from "../styles";
import { motion } from "framer-motion";
import * as images from "../assets/index";
const Home = () => {
  return (
    <div className={`${styles.paddingY}`}>
      <section className="bg">
        <div className="max-w-7xl flex flex-row justify-end items-center h-screen -mt-18 mx-auto">
          <div className="w-[60%]">
            <motion.p
              initial={{ y: -20, opacity: 0 }}
              animate={{ y: 0, opacity: 1 }}
              transition={{ type: "spring", stiffness: 100 }}
              className="text-[45px] font-bold"
            >
              Votre partenaire fiable pour
              <br />
              l’achat de{" "}
              <span className="bg-linear-to-r from-sheen-green to-blue-jeans bg-clip-text text-transparent">
                médicaments en gros
              </span>
            </motion.p>
            <motion.p
              initial={{ opacity: 0 }}
              animate={{ opacity: 1 }}
              transition={{ delay: 0.5 }}
              className="text-[18px] mt-9 font-medium text-black/70"
            >
              Simplifiez vos approvisionnements pharmaceutiques avec une
              plateforme rapide, sécurisée et conforme aux normes.
            </motion.p>
            <motion.button
              initial={{ opacity: 0 }}
              animate={{ opacity: 1 }}
              transition={{ delay: 0.5 }}
              className="mt-16 w-[200px] text-[15px] font-semibold border-2 border-green-pigment text-green-pigment py-2 rounded-full hover:cursor-pointer hover:bg-green-pigment hover:text-white transition-all"
              onClick={() => (window.location.href = "/catalogue")}
            >
              Acheter Maintenant
            </motion.button>
          </div>
          <div className="w-[39%]">
            <motion.img
              initial={{ y: -20, opacity: 0 }}
              animate={{ y: 0, opacity: 1 }}
              transition={{ type: "spring", stiffness: 100, delay: 0.3 }}
              src={images.meds}
            />
          </div>
        </div>
      </section>

      <section className="max-w-7xl mx-auto flex flex-col items-center justify-center">
        <motion.p
          initial={{ opacity: 0 }}
          animate={{ opacity: 1 }}
          transition={{ delay: 0.5 }}
          className="text-[35px] font-semibold"
        >
          Pourquoi GroMed ?
        </motion.p>
        <div className="mt-20 w-full flex flex-wrap items-center justify-center gap-10">
          <div className="flex flex-col items-center justify-start px-4 py-9 w-[300px] h-[250px] shadow-2xl hover:shadow-blue-jeans/50 rounded-3xl">
            <div className="w-[50px] h-[50px] flex items-center justify-center">
              <img src={images.distribution_icon} alt="icon" />
            </div>

            <p className="font-semibold mt-6">Distribution certifiée</p>
            <p className="mt-3 text-[14px] text-center ">
              Produits 100 % traçables et conformes aux normes européennes
            </p>
          </div>
          <div className="flex flex-col items-center justify-start px-4 py-9 w-[300px] h-[250px] shadow-2xl hover:shadow-blue-jeans/50 rounded-3xl">
            <div className="w-20 h-[50px] flex items-center justify-center">
              <img src={images.livraison_icon} alt="icon" />
            </div>

            <p className="font-semibold mt-6">Livraison rapide et fiable</p>
            <p className="mt-3 text-[14px] text-center">
              Gestion logistique optimisée pour les pharmacies et hôpitaux
            </p>
          </div>
          <div className="flex flex-col items-center justify-start px-4 py-9 w-[300px] h-[250px] shadow-2xl hover:shadow-blue-jeans/50 rounded-3xl">
            <div className="w-[70px] h-[50px] flex items-center justify-center">
              <img src={images.tarif_icon} alt="icon" />
            </div>
            <p className="font-semibold mt-6">Tarifs compétitifs</p>
            <p className="mt-3 text-[14px] text-center">
              Achat en gros à prix préférentiels
            </p>
          </div>
          <div className="flex flex-col items-center justify-start px-4 py-9 w-[300px] h-[250px] shadow-2xl hover:shadow-blue-jeans/50 rounded-3xl">
            <div className="w-[50px] h-[50px] flex items-center justify-center">
              <img src={images.securite_icon} alt="icon" />
            </div>

            <p className="font-semibold mt-6">Sécurité & conformité</p>
            <p className="mt-3 text-[14px] text-center">
              Conformité avec les réglementations pharmaceutiques
            </p>
          </div>
          <div className="flex flex-col items-center justify-start px-4 py-9 w-[300px] h-[250px] shadow-2xl hover:shadow-blue-jeans/50 rounded-3xl">
            <div className="w-20 h-[50px] flex items-center justify-center">
              <img src={images.support_icon} alt="icon" />
            </div>
            <p className="font-semibold mt-6">Support dédié</p>
            <p className="mt-3 text-[14px] text-center">
              Accompagnement personnalisé pour les commandes importantes
            </p>
          </div>
        </div>
      </section>
    </div>
  );
};

export default Home;
