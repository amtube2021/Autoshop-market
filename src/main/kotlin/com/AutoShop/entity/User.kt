package com.AutoShop.entity

import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.*
import java.time.LocalDateTime
import kotlin.collections.*

@Entity(name = "User")
data class User (
    @Id
    @GeneratedValue(GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(nullable = false)
    var nom: String = "",

    @Column(nullable = false , unique = true)
    var email: String = "",

    @Column(nullable = false)
    var passWord: String = "",

    @Column(nullable = false)
    var role: Role = Role.ACHETEUR,

    var telephone: String = "",
    var adresse: String = "",

    @Column(nullable = false)
    var dateInscription: LocalDateTime = LocalDateTime.now(),

    //raltions
    @OneToMany(mappedBy = "vendeure", cascade = [CascadeType.ALL], orphanRemoval = true)
    @JsonIgnore
    var piece: MutableList<Piece> = mutableListOf(),

    @OneToMany(mappedBy = "acheteur", cascade = [CascadeType.ALL], orphanRemoval = true)
    @JsonIgnore
    var commandes: MutableList<Commande> = mutableListOf()

    )