package kr.ac.kumoh.s20230815.w26w14_backend.domain.routines.repository

import kr.ac.kumoh.s20230815.w26w14_backend.domain.routines.entity.Routines
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.*

interface SpringDataRoutineRepository : JpaRepository<Routines, UUID> {
    fun findByIdAndUserId(id: UUID, userId: UUID): Routines?
    fun findAllByUserIdOrderByCreatedAtDesc(userId: UUID): List<Routines>
    fun deleteByIdAndUserId(id: UUID, userId: UUID): Long
}

@Repository
class JpaRoutinesRepository(
    private val jpaRepository: SpringDataRoutineRepository
) : RoutinesRepository {

    override fun save(routines: Routines): Routines =
        jpaRepository.save(routines)

    override fun findByIdAndUserId(id: UUID, userId: UUID): Routines? =
        jpaRepository.findByIdAndUserId(id, userId)

    override fun findAllByUserId(userId: UUID): List<Routines> =
        jpaRepository.findAllByUserIdOrderByCreatedAtDesc(userId)

    override fun deleteByIdAndUserId(id: UUID, userId: UUID): Boolean =
        jpaRepository.deleteByIdAndUserId(id, userId) > 0
}