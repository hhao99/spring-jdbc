package com.vgc.blog

import org.springframework.web.bind.annotation.*
import org.springframework.http.ResponseEntity
@RestController
@RequestMapping("/api/v1/users")
class UserControllers(val service: UserService) {
    
    @GetMapping
    fun index() = service.findAll()
    
}