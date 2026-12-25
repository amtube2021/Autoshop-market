package com.AutoShop.entity

import jakarta.persistence.*
import org.apache.catalina.User
import org.springframework.context.annotation.Description
import java.time.LocalDateTime

@Entity(name = "Piece")
data class Piece (

    @Id
    @GeneratedValue(GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(nullable = false)
    var nom: String = "",

    var description: String? = null,

    @Column(nullable = false)
    var Prix: Double = 0.0,

    @Column(nullable = false)
    var quantiteStock: Int = 0,

    var marque: String? = null,
    var modeleCompatible: String? = null,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var etat: EtatPiece = EtatPiece.NEUF,

    var imageUrl: String? = null,

    @Column(nullable = false)
    var dateAjout: LocalDateTime = LocalDateTime.now(),

    //RELATIONS
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categorie_id")
    var categorie: Categorie? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Vendeur_id", nullable = false)
    var vendeur: User
    )