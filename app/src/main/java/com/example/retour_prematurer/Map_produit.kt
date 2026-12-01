package com.example.retour_prematurer
data class Product(
    val name: String,
    val price: Double
)

fun main() {

    val produit1 = Product("T-Shirt", 15.0)
    val produit2 = Product("Valise", 120.0)
    val produit3 = Product("Pantalon", 35.0)
    val produit4 = Product("Chaussure", 80.0)
    val produit5 = Product("Casquette", 10.0)

    val produits = mapOf(
        "produit1" to produit1,
        "produit2" to produit2,
        "produit3" to produit3,
        "produit4" to produit4,
        "produit5" to produit5
    )

    for ((key, produit) in produits) {
        println("$key : ${produit.name} - ${produit.price}$")
    }
}
