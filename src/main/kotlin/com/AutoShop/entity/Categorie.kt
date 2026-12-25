package com.AutoShop.entity

import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.*


@Entity(name = "Categorie")
data class Categorie (
    @Id
    @GeneratedValue(GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(nullable = false)
    var nom: String = "",

    var descreption: String? = "",

    @OneToMany(mappedBy = "categorie", cascade = [CascadeType.ALL], orphanRemoval = true)
    @JsonIgnore
    var pieces: MutableList<Piece> = mutableListOf()
)