package com.AutoShop.service

import com.AutoShop.entity.Commande
import com.AutoShop.entity.User
import com.AutoShop.repository.CommandRepository
import org.springframework.stereotype.Service

@Service
class CommandService(
    private val commandRepository: CommandRepository
) {
    //list all users
    fun findAll(): List<Commande> {
        return commandRepository.findAll()
    }
    //look by ID
    fun findById(id: Long): Commande? {
        return commandRepository.findById(id).orElse(null)
    }
    //make new user
    fun create(commande: Commande): Commande {
        if(!commandRepository.existsById(commande.id)) {
            throw IllegalArgumentException("User with ID ${commande.id} already exists")
        }
        return commandRepository.save(commande)
    }
    fun update(id: Long, updatedCommande: Commande): Commande? {
        val existing = commandRepository.findById(id)
        if (existing.isPresent) {
            val commande = existing.get()
            commande.dateCommand = updatedCommande.dateCommand
            commande.statutCommande = updatedCommande.statutCommande
            commande.montantTotal = updatedCommande.montantTotal
            commande.adresseLivraison = updatedCommande.adresseLivraison
            return commandRepository.save(commande)
        }
        return null
    }
    fun deleteById(id: Long): Boolean {
        return if( commandRepository.existsById(id)) {
            commandRepository.deleteById(id)
            true
        }else {
            false
        }
    }
}
