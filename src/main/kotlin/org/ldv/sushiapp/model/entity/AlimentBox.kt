package org.ldv.sushiapp.model.entity

import jakarta.persistence.*
import org.ldv.sushiapp.model.id.AlimentBoxId

@Entity
@Table(name= "aliments_boxes")
class AlimentBox(
    @EmbeddedId
    val alimentBoxId: AlimentBoxId,

    @ManyToOne
    @MapsId("boxId")
    @JoinColumn(name = "fk_box_id")
    val box: Box,

    @ManyToOne
    @MapsId(value = "alimentId")
    @JoinColumn(name = "fk_aliment_id")

    val aliment: Aliment,

    val quantite: Int
) {
}