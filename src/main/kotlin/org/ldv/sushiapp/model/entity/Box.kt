package org.ldv.sushiapp.model.entity

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.JoinTable
import jakarta.persistence.ManyToMany
import jakarta.persistence.OneToMany
import jakarta.persistence.Table


@Entity
@Table(name = "boxes")
class Box(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val boxId: Long,

    var nom: String,
    var nbPieces: Int,
    var prix: Double,
    var nomImage: String,

    @ManyToMany
    @JoinTable(
        name = "saveurs_boxes",
        joinColumns = [JoinColumn(name = "fk_box_id")],
        inverseJoinColumns = [JoinColumn(name = "fk_saveur_id")]
    )
    val saveurs: MutableSet<Saveur>,

    @OneToMany(mappedBy = "box")
    val alimentBoxes: MutableList<AlimentBox>
) {
}