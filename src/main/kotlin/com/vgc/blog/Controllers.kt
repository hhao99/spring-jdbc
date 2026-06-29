package com.vgc.blog

import org.springframework.web.bind.annotation.*
import org.springframework.http.ResponseEntity
@RestController
@CrossOrigin(origins=["http://localhost:4200"])
@RequestMapping("/api/v1/users")
class UserControllers(val service: UserService) {
    
    @GetMapping
    fun index() = service.findAll()
    
    @GetMapping("/{id}")
    fun getUser(@PathVariable id: Long): ResponseEntity<User> {
        val user = service.findById(id)
        return if(user != null) {
            ResponseEntity.ok(user)
        } else {
            ResponseEntity.notFound().build()
        }
    }
    
    @PostMapping
    fun createUser(@RequestBody user: User) = service.create(user)
    
    @DeleteMapping("/{id}")
    fun deleteUser(@PathVariable id: Long) = service.delete(id)
    
    @PutMapping("/{id}")
    fun updateUser(@PathVariable id: Long, @RequestBody user: User): ResponseEntity<User>{
        val updatedUser = service.update(id,user)
        return if(updatedUser != null) {
            ResponseEntity.ok(updatedUser)
        } else {
            ResponseEntity.notFound().build()
        }
    }
    
    
}