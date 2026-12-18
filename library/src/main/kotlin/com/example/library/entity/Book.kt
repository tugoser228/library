
package com.example.library.entity

import jakarta.persistence.*
import java.time.LocalDate

@Entity
@Table(name = "books")
class Book(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,

    @Column(nullable = false)
    var title: String,

    @Column(nullable = false)
    var isbn: String,

    @Column(name = "publication_date")
    var publicationDate: LocalDate? = null,

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "author_id")
    var author: Author? = null,

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "category_id")
    var category: Category? = null,

    @Column(name = "available_copies")
    var availableCopies: Int = 0,

    @OneToMany(mappedBy = "book")
    var loans: MutableList<Loan> = mutableListOf()
)
