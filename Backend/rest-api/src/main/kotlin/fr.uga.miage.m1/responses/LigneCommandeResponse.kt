package fr.uga.miage.m1.responses

class LigneCommandeResponse (
        val idLigne: Long,
        val cip: Long,
        val libelle: String?,
        val quantite: Int,
        val prixAchat: Double,
        val livrable: Int

)