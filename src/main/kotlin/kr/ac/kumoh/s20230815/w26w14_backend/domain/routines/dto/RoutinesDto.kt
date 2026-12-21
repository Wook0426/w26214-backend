package kr.ac.kumoh.s20230815.w26w14_backend.domain.routines.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import kr.ac.kumoh.s20230815.w26w14_backend.domain.routines.entity.Routines
import java.time.OffsetDateTime
import java.util.*

@Schema(description = "운동 루틴 생성 요청")
data class CreateRoutineDtoRequest(
    @field:NotBlank(message = "운동 요일을 입력해 주세요.")
    @field:Schema(description = "운동 요일", example = "월, 수, 금")
    val days: String,

    @field:NotBlank(message = "루틴 이름을 입력해 주세요.")
    @field:Schema(description = "루틴 이름", example = "상체 운동")
    val name: String,

    @field:NotBlank(message = "운동 내용을 입력해 주세요.")
    @field:Schema(description = "운동 내용", example = "벤치프레스 10회 3세트")
    val description: String
) {
    // Controller가 로그인한 사용자의 JWT에서 꺼낸 ID를 Service를 통해 전달받습니다.
    fun toEntity(userId: UUID) = Routines(
        userId = userId,
        days = days,
        name = name,
        description = description
    )
}

@Schema(description = "운동 루틴 수정 요청")
data class UpdateRoutineRequest(
    @field:NotBlank(message = "운동 요일을 입력해 주세요.")
    @field:Schema(example = "화, 목")
    val days: String,

    @field:NotBlank(message = "루틴 이름을 입력해 주세요.")
    @field:Schema(example = "하체 운동")
    val name: String,

    @field:NotBlank(message = "운동 내용을 입력해 주세요.")
    @field:Schema(example = "스쿼트 12회 3세트")
    val description: String
)

@Schema(description = "운동 루틴 응답")
data class RoutineDtoResponse(
    val id: UUID,
    val createdAt: OffsetDateTime,
    val userId: UUID,
    val days: String,
    val name: String,
    val description: String
) {
    companion object {
        fun from(routines: Routines) = RoutineDtoResponse(
            id = routines.id,
            createdAt = routines.createdAt,
            userId = routines.userId,
            days = routines.days,
            name = routines.name,
            description = routines.description
        )
    }
}