package org.ldv.sushiapp.dao

import org.ldv.sushiapp.model.entity.AlimentBox
import org.ldv.sushiapp.model.id.AlimentBoxId
import org.springframework.data.jpa.repository.JpaRepository

interface AlimentboxDao : JpaRepository<AlimentBox, AlimentBoxId> {
}