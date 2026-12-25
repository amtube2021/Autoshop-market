package com.AutoShop.repository

import com.AutoShop.entity.Categorie
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

interface CategorieRepository: JpaRepository<Categorie, Long> {
}