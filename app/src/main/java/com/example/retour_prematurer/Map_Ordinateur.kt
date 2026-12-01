package com.example.retour_prematurer
class Marque (val name: String, val price: Double)

fun main() {

    val produit1 = Marque("Lenovo", 500.0)
    val produit2 = Marque("Dell", 600.0)
    val produit3 = Marque("HP", 700.0)
    val produit4 = Marque("Asus", 800.0)
    val produit5 = Marque("Acer", 400.0)

    val ordinateurs = listOf(
        mapOf("computer_type" to produit1.name, "price" to produit1.price),
        mapOf("computer_type" to produit2.name, "price" to produit2.price),
        mapOf("computer_type" to produit3.name, "price" to produit3.price),
        mapOf("computer_type" to produit4.name, "price" to produit4.price),
        mapOf("computer_type" to produit5.name, "price" to produit5.price)
    )

    for (ordinateur in ordinateurs) {

        val marque = ordinateur["computer_type"] as String
        val prix = ordinateur["price"] as Double

        val reduction = when (marque) {
            "Lenovo" -> 0.20
            "Dell" -> 0.10
            "HP" -> 0.15
            else -> 0.0
        }

        val prixFinal = prix - (prix * reduction)

        println("Marque : $marque")
        println("Prix initial : $prix$")
        println("Réduction : ${reduction * 100}%")
        println("Prix final : $prixFinal$")
        println("------------------------")
    }
}
