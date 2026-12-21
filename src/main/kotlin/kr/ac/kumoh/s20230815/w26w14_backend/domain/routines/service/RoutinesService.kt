package kr.ac.kumoh.s20230815.w26w14_backend.domain.routines.service

import kr.ac.kumoh.s20230815.w26w14_backend.domain.routines.dto.CreateRoutineDtoRequest
import kr.ac.kumoh.s20230815.w26w14_backend.domain.routines.dto.RoutineDtoResponse
import kr.ac.kumoh.s20230815.w26w14_backend.domain.routines.dto.UpdateRoutineRequest
import kr.ac.kumoh.s20230815.w26w14_backend.domain.routines.repository.RoutinesRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.*

@Service
@Transactional(readOnly = true)     //중간에 삑나면 rollback, 모두 성공해야 commit
                //L get으로 시작하는 메서드 성능 최적화 - 데이터를 바꿀땐 write 트랜젝션으로 설정
class RoutineService(
    private val routinesRepository: RoutinesRepository
) {
    @Transactional
    fun createRoutine(userId: UUID, request: CreateRoutineDtoRequest): RoutineDtoResponse {
        val saved = routinesRepository.save(request.toEntity(userId)) //요청 dto를 entity로 변경
        return RoutineDtoResponse.from(saved)
    }

    fun getRoutine(userId: UUID, id: UUID): RoutineDtoResponse {
        val routine = routinesRepository.findByIdAndUserId(id, userId)
            ?: throw NoSuchElementException("해당 ID의 운동 루틴을 찾을 수 없습니다: $id")
        return RoutineDtoResponse.from(routine)
    }

    fun getAllRoutines(userId: UUID): List<RoutineDtoResponse> =
        routinesRepository.findAllByUserId(userId).map(RoutineDtoResponse::from) //map: 각 항목에 from 적용 (함수참조)
        //반환시 dto로 변경
        // db의 schema가 바뀌어도 client는 songRepository만 참조 - service변경 필요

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