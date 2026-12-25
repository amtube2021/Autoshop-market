package com.AutoShop.service

import com.AutoShop.entity.User
import com.AutoShop.repository.UserRepository
import org.springframework.stereotype.Service
import java.util.Optional

@Service
class UserService (
    private val userRepository: UserRepository
){
    //list all users
    fun findAll(): List<User> {
        return userRepository.findAll()
    }

    //look by ID
    fun findById(id: Long): Optional<User> {
        return userRepository.findById(id)
    }

    //make new user
    fun create(user: User): User {
        if(!userRepository.existsById(user.id)) {
            throw IllegalArgumentException("User with ID ${user.id} already exists")
        }
        return userRepository.save(user)
    }


    //edit a user
    fun update(id: Long, updatedUser: User): User? {
        val existing = userRepository.findById(id)
        if (existing.isPresent) {
            val  user = existing.get()
            user.nom = updatedUser.nom
            user.email = updatedUser.email
            user.passWord = updatedUser.passWord
            user.role = updatedUser.role
            user.telephone = updatedUser.telephone
            user.adresse = updatedUser.adresse
            user.dateInscription = updatedUser.dateInscription
            return userRepository.save(user)
        }
        return null
    }

    //delete a user
    fun deleteById(id: Long): Boolean {
        return if( userRepository.existsById(id)) {
            userRepository.deleteById(id)
            true
        }else {
            false
        }
    }
}