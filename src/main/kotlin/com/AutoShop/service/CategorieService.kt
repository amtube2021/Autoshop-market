package com.AutoShop.service

import com.AutoShop.entity.Categorie
import com.AutoShop.repository.CategorieRepository
import org.springframework.stereotype.Service


@Service
class CategorieService (
    private val categorieRepository: CategorieRepository
    ) {
    //get all
    fun findAll(): List<Categorie> {
        return categorieRepository.findAll()
    }
    //get by id
    fun findById(id: Long): Categorie? {
        return categorieRepository.findById(id).orElse(null)
    }
    //create
    fun create(categorie: Categorie): Categorie {
        return categorieRepository.save(categorie)
    }
}