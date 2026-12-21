package kr.ac.kumoh.s20230815.w26w14_backend.domain.routines.repository

import kr.ac.kumoh.s20230815.w26w14_backend.domain.routines.entity.Routines
import java.util.*

//service는 이 interface에 의존
// "동작"의 이름과 타입만 선언 -> 실제 처리는 각자 구현체가 담당

interface RoutinesRepository {
    fun save(routines: Routines): Routines ////객체저장 -> 함수반환
    fun findByIdAndUserId(id: UUID, userId: UUID): Routines? ////nullable
    fun findAllByUserId(userId: UUID): List<Routines>
    fun deleteByIdAndUserId(id: UUID, userId: UUID): Boolean
}