package com.vgc.blog
import org.springframework.stereotype.Service

@Service
class UserService(val userRepo: UserRepository) {
    
    fun findAll() = userRepo.findAll()
    
}