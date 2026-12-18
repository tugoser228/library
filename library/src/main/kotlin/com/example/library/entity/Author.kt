
package com.example.library.entity

import jakarta.persistence.*
import java.time.LocalDate

@Entity
@Table(name = "authors")
class Author(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    var firstName: String,

    @Column(nullable = false)
    var lastName: String,

    @Column(name = "birth_date")
    var birthDate: LocalDate? = null,

    var biography: String? = null,

    @OneToMany(mappedBy = "author")
    var books: MutableList<Book> = mutableListOf()
)
