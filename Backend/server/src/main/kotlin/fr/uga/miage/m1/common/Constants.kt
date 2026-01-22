package fr.uga.miage.m1.common


object Constants {

    object Messages {
        const val PRODUCT_ADDED_TO_CART = "Produit ajouté au panier"
        const val COMMAND_CONVERTED_TO_TYPE = "Commande convertie en type avec succès"
        const val QUANTITY_UPDATED = "Quantité mise à jour avec succès"
        const val LINE_DELETED = "Ligne de commande supprimée avec succès"
        const val LOGOUT_SUCCESS = "Déconnexion réussie"
        const val CART_FILLED_FROM_TYPE = "Panier rempli avec succès depuis le type '%s'"
    }

    object Command {
        const val CART_DESCRIPTION = "Panier"
    }

    object LineAction {
        const val ADDED = "ADDED"
        const val UPDATED = "UPDATED"
    }

    object Auth {
        const val COOKIE_NAME = "AUTH_TOKEN"
        const val COOKIE_PATH = "/"
        const val COOKIE_SAME_SITE = "lax"
        const val BEARER_PREFIX = "Bearer "
        const val VALIDITY_DAYS = 30L
        const val JWT_SECRET_DEFAULT = "changeThisSecretToSomethingVeryLongAndSafe"
    }

    object Api {
        const val AUTH_REGISTER_PATH = "/api/auth/register"
        const val AUTH_LOGIN_PATH = "/api/auth/login"
        const val AUTH_LOGOUT_PATH = "/api/auth/logout"
    }

    object Database {
        const val SCHEMA_NAME = "BERDAIA"
    }

    object Pagination {
        const val DEFAULT_PAGE = 0
        const val DEFAULT_SIZE = 15
        const val DEFAULT_SEARCH_SIZE = 20
    }
}
