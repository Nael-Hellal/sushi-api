package org.ldv.sushiapp.dao

import org.ldv.sushiapp.model.entity.Box
import org.springframework.data.jpa.repository.JpaRepository
interface BoxDao : JpaRepository<Box, Long> {
}