package kr.ac.kumoh.s20230815.w26w14_backend.domain.routines.repository

import kr.ac.kumoh.s20230815.w26w14_backend.domain.routines.entity.Routines
import java.util.*

interface RoutinesRepository {
    fun save(routines: Routines): Routines
    fun findByIdAndUserId(id: UUID, userId: UUID): Routines?
    fun findAllByUserId(userId: UUID): List<Routines>
    fun deleteByIdAndUserId(id: UUID, userId: UUID): Boolean
}