package com.AutoShop.repository

import com.AutoShop.entity.Categorie
import com.AutoShop.entity.Commande
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

interface CommandRepository: JpaRepository<Commande, Long>  {
}