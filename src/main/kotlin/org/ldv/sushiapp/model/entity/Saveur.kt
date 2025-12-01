package org.ldv.sushiapp.model.entity

import jakarta.persistence.*

@Entity
@Table(name = "saveurs")
class Saveur(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val saveurId: Long,

    val nom: String,

    @ManyToMany(mappedBy = "saveurs")
    val boxes: MutableSet<Box>
) {
}