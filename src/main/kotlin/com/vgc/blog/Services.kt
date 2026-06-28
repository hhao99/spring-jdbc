package com.vgc.blog
import org.springframework.stereotype.Service

@Service
class UserService(val userRepo: UserRepository) {
    
    fun findAll() = userRepo.findAll()
    fun findById(id: Long) = userRepo.findById(id).orElse(null)
    fun create(user: User) = userRepo.save(user)
    fun delete(id: Long) = userRepo.deleteById(id)
    fun update(id: Long, user: User): User? {
        val existingUser = userRepo.findById(id).orElse(null)?: return null
        
        existingUser.apply {
            name = user.name
        }
        return userRepo.save(existingUser)
    }
}