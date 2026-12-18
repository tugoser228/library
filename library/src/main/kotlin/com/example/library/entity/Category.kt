
package com.example.library.entity

import jakarta.persistence.*

@Entity
@Table(name = "categories")
class Category(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false, unique = true)
    var name: String,

    var description: String? = null,

    @OneToMany(mappedBy = "category")
    var books: MutableList<Book> = mutableListOf()
)
