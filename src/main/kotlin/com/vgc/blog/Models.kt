package com.vgc.blog
import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Table
import org.springframework.data.relational.core.mapping.Column


import org.springframework.data.repository.CrudRepository
@Table("USERS")
data class User(
    @Id
    val id: Long? = null,
    var name: String
)

interface UserRepository: CrudRepository<User, Long>




