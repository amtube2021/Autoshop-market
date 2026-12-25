package com.AutoShop.entity

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity(name = "Commande")
data class Commande (
    @Id
    @GeneratedValue(GenerationType.IDENTITY)
    var id: Long? = null,
    var dateCommand: LocalDateTime = LocalDateTime.now(),
    var statutCommande: StatutCommande = StatutCommande.EN_ATTENT,
    var montantTotal: Double = 0.0,
    var adresseLivraison: String? = null,

    //Relation
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "acheteur_id", nullable = false)
    var acheteur: User
    )