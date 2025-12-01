package org.ldv.sushiapp.dao

import org.ldv.sushiapp.model.entity.Aliment
import org.springframework.data.jpa.repository.JpaRepository

interface AlimentDao : JpaRepository<Aliment, Long> {
}