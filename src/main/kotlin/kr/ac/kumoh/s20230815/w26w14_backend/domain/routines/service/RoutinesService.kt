package kr.ac.kumoh.s20230815.w26w14_backend.domain.routines.service

import kr.ac.kumoh.s20230815.w26w14_backend.domain.routines.dto.CreateRoutineDtoRequest
import kr.ac.kumoh.s20230815.w26w14_backend.domain.routines.dto.RoutineDtoResponse
import kr.ac.kumoh.s20230815.w26w14_backend.domain.routines.dto.UpdateRoutineRequest
import kr.ac.kumoh.s20230815.w26w14_backend.domain.routines.repository.RoutinesRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.*

@Service
@Transactional(readOnly = true)
class RoutineService(
    private val routinesRepository: RoutinesRepository
) {
    @Transactional
    fun createRoutine(userId: UUID, request: CreateRoutineDtoRequest): RoutineDtoResponse {
        val saved = routinesRepository.save(request.toEntity(userId))
        return RoutineDtoResponse.from(saved)
    }

    fun getRoutine(userId: UUID, id: UUID): RoutineDtoResponse {
        val routine = routinesRepository.findByIdAndUserId(id, userId)
            ?: throw NoSuchElementException("해당 ID의 운동 루틴을 찾을 수 없습니다: $id")
        return RoutineDtoResponse.from(routine)
    }

    fun getAllRoutines(userId: UUID): List<RoutineDtoResponse> =
        routinesRepository.findAllByUserId(userId).map(RoutineDtoResponse::from)

    @Transactional
    fun updateRoutine(userId: UUID, id: UUID, request: UpdateRoutineRequest): RoutineDtoResponse {
        val existing = routinesRepository.findByIdAndUserId(id, userId)
            ?: throw NoSuchElementException("해당 ID의 운동 루틴을 찾을 수 없습니다: $id")

        existing.days = request.days
        existing.name = request.name
        existing.description = request.description

        return RoutineDtoResponse.from(routinesRepository.save(existing))
    }

    @Transactional
    fun deleteRoutine(userId: UUID, id: UUID) {
        if (!routinesRepository.deleteByIdAndUserId(id, userId)) {
            throw NoSuchElementException("삭제할 운동 루틴을 찾을 수 없습니다: $id")
        }
    }
}