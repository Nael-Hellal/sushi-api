package org.ldv.sushiapp.dao

import org.ldv.sushiapp.model.entity.Saveur
import org.springframework.data.jpa.repository.JpaRepository
interface SaveurDao : JpaRepository<Saveur, Long> {
}