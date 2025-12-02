package org.ldv.sushiapp.service

import org.ldv.sushiapp.dto.BoxDtoApi
import org.ldv.sushiapp.model.entity.Box
import org.ldv.sushiapp.dto.AlimentBoxDtoApi

fun boxToBoxDtoApi(box: Box): BoxDtoApi {
    return BoxDtoApi(
        box.boxId,
        box.nbPieces,
        box.nom,
        box.nomImage,
        box.prix,
        HashSet(box.saveurs.stream().map { it.nom }.toList()),
        box.alimentBoxes.stream().map { AlimentBoxDtoApi(it.aliment.nom, it.quantite) }.toList()
    )
}