package kr.ac.kumoh.s20230815.w26w14_backend.domain.routines.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import kr.ac.kumoh.s20230815.w26w14_backend.domain.routines.entity.Routines
import java.time.OffsetDateTime
import java.util.*
//DTO : request, response형식 구조 (클라이언트 <-> controller <-> service 데이터 캡슐 객체)
//.dto					//데이터 전송객체
//	=  CreateSongRequest, UpdateSongRequestm SongResponse로 요청과 응답을 분리
@Schema(description = "운동 루틴 생성 요청") // = 개발자용 html = 사용x
data class CreateRoutineDtoRequest( //요청처리 테이블 형태
    @field:NotBlank(message = "운동 요일을 입력해 주세요.") //not null
    @field:Schema(description = "운동 요일", example = "월, 수, 금")   //예시문
    val days: String,

    @field:NotBlank(message = "루틴 이름을 입력해 주세요.")
    @field:Schema(description = "루틴 이름", example = "상체 운동")
    val name: String,

    @field:NotBlank(message = "운동 내용을 입력해 주세요.")
    @field:Schema(description = "운동 내용", example = "벤치프레스 10회 3세트")
    val description: String
) {
    // Controller가 로그인한 사용자의 JWT에서 꺼낸 ID를 Service를 통해 전달받습니다.
    fun toEntity(userId: UUID) = Routines( //dto -> entity 변환함수 - 얘는 스키마 밖에 존재
        userId = userId, // 엔티티니까 테이블 명에 맞춰서 대입 - 등호 사용!
        days = days,
        name = name,
        description = description
    )
}

@Schema(description = "운동 루틴 수정 요청") //dto -> entity 변환함수 - 얘는 스키마 밖에 존재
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
data class RoutineDtoResponse( //응답처리 테이블 형태
    val id: UUID,
    val createdAt: OffsetDateTime,
    val userId: UUID,
    val days: String,
    val name: String,
    val description: String
) {
    companion object { //함수를 객체미리선언
        fun from(routines: Routines) = RoutineDtoResponse( //entry -> dto 변환함수
            id = routines.id, //함수.id로 db값 들고오기 -> 생성자변수 대입
            createdAt = routines.createdAt,
            userId = routines.userId,
            days = routines.days,
            name = routines.name,
            description = routines.description
        )
    }
}