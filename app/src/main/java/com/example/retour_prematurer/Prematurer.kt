package com.example.retour_prematurer

// Une List de nom-utilisateur enregistrés.
val nomUtilidateurEnregistres =
    mutableListOf("fatshi_tshilombo", "sphinx_mulumba")

// Une List d’emails enregistrés.
val emailEnregistres =
    mutableListOf("tshilombo@example.com", "mulumba@example.com")

fun enregistrementUtilisateur(
    nomUtilisateur: String,
    email: String
): String {
    var message: String

    // Nous exitons prématurément si le nom utilisateur est déjà pris.
    if (nomUtilisateur in nomUtilidateurEnregistres) {
        return "Ce nom utilisateur est déjà pris. SVP choisissez un autre."
    }

    // Nous exitons prématurément si l’email est déjà pris.
    if (email in emailEnregistres) {
        return "Cet email est déjà pris. SVP choisissez un autre."
    }

    // Continuer avec l’enregistrement si le nom utilisateur et l’email
    // sont disponibles.
    nomUtilidateurEnregistres.add(nomUtilisateur)
    emailEnregistres.add(email)

    return "Enregistrement Utilisateur réussi: $nomUtilisateur"
}

fun main() {
    println(
        enregistrementUtilisateur(
            "sphinx_mulumba",
            "mobutu@example.com"
        )
    )
    // Ce nom utilisateur est déjà pris. SVP choisissez un autre.

    println(
        enregistrementUtilisateur(
            "leopard_mobutu",
            "mobutu@example.com"
        )
    )
    // Enregistrement Utilisateur réussi: leopard_mobutu
}