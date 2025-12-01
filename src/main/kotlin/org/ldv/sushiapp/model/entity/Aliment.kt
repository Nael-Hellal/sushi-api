package org.ldv.sushiapp.model.entity

import jakarta.persistence.*

@Entity
@Table(name= "aliments")
class Aliment(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val alimentId: Long,

    val nom: String,

    @OneToMany(mappedBy = "aliments")
    val alimentBoxes: MutableList<AlimentBox>
) {
}