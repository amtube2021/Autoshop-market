package com.AutoShop.service

import com.AutoShop.repository.PieceRepository
import com.AutoShop.entity.Piece
import org.springframework.stereotype.Service

@Service
class PieceService (
    private val pieceRepository: PieceRepository
    ) {
    //list all users
    fun findAll(): List<Piece> {
        return pieceRepository.findAll()
    }
    //look by ID
    fun findById(id: Long): Piece? {
        return pieceRepository.findById(id).orElse(null)
    }
    //make new user
    fun create(piece: Piece): Piece {
        if(!pieceRepository.existsById(piece.id)) {
            throw IllegalArgumentException("User with ID ${piece.id} already exists")
        }
        return pieceRepository.save(piece)
    }
    //edit a user
    fun update(id: Long, updatedPiece: Piece): Piece? {
        val existing = pieceRepository.findById(id)
        if (existing.isPresent) {
            val piece = existing.get()
            piece.nom = updatedPiece.nom
            piece.description = updatedPiece.description
            piece.Prix = updatedPiece.Prix
            piece.quantiteStock = updatedPiece.quantiteStock
            piece.marque = updatedPiece.marque
            piece.modeleCompatible = updatedPiece.modeleCompatible
            piece.etat = updatedPiece.etat
            piece.imageUrl = updatedPiece.imageUrl
            piece.dateAjout = updatedPiece.dateAjout
            return pieceRepository.save(piece)
        }
        return null
    }
    //delete a user
    fun deleteById(id: Long): Boolean {
        return if( pieceRepository.existsById(id)) {
            pieceRepository.deleteById(id)
            true
        }else {
            false
        }
    }
}
