package com.AutoShop.repository

import com.AutoShop.entity.Categorie
import com.AutoShop.entity.Piece
import com.AutoShop.entity.EtatPiece
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

interface PieceRepository: JpaRepository<Piece, Long>  {
}