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
    override fun save(routines: Routines): Routines =   //interface를 본격구현 (재정의)
        jpaRepository.save(routines)

    override fun findByIdAndUserId(id: UUID, userId: UUID): Routines? = // ? : null이면 오른쪽 값 사용하라.
        jpaRepository.findByIdAndUserId(id, userId)     //song의 id를 key로 저장

    override fun findAllByUserId(userId: UUID): List<Routines> =
        jpaRepository.findAllByUserIdOrderByCreatedAtDesc(userId)   //시간순서대로 정렬(sorted)

    override fun deleteByIdAndUserId(id: UUID, userId: UUID): Boolean = // 지우고 지워진 곡을 받음 (없으면 null)
        jpaRepository.deleteByIdAndUserId(id, userId) > 0
}