package kr.ac.kumoh.s20230815.w26w14_backend.domain.routines.controller

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import kr.ac.kumoh.s20230815.w26w14_backend.domain.routines.dto.CreateRoutineDtoRequest
import kr.ac.kumoh.s20230815.w26w14_backend.domain.routines.dto.RoutineDtoResponse
import kr.ac.kumoh.s20230815.w26w14_backend.domain.routines.dto.UpdateRoutineRequest
import kr.ac.kumoh.s20230815.w26w14_backend.domain.routines.service.RoutineService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.web.bind.annotation.*
import java.util.*

@Tag(name = "Routines", description = "운동 루틴 관리 API")   //api들을 그룹으로 묶음
@RestController             //반환객체를 JSON으로 response에 전송 (view없음)
@RequestMapping("/api/v1/routines")     //http전송 웹 위치
class RoutineController(
    private val routineService: RoutineService
) {
    @Operation(summary = "루틴 등록")       //그냥 요약 도출장치 - scalar문서 표시
    @PostMapping        //다시 전송을 위해 mapping
    fun createRoutine(
        @AuthenticationPrincipal jwt: Jwt,
        @Valid @RequestBody request: CreateRoutineDtoRequest    //field의 유효성을 검사하고, JSON을 dto단위로 변경
    ): ResponseEntity<RoutineDtoResponse> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(routineService.createRoutine(userId, request))
    }

    @Operation(summary = "루틴 조회")
    @GetMapping("/{id}")
    fun getRoutine(
        @AuthenticationPrincipal jwt: Jwt,
        @PathVariable id: UUID              //url값을 UUID로 바꿔 인자에 삽입
    ): ResponseEntity<RoutineDtoResponse> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.ok(routineService.getRoutine(userId, id))
    }   //http상태코드 지정 response 만듦

    @Operation(summary = "전체 조회")
    @GetMapping
    fun getAllRoutines(
        @AuthenticationPrincipal jwt: Jwt
    ): ResponseEntity<List<RoutineDtoResponse>> {  //결과를 리스트로 반환 - 전체니까
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.ok(routineService.getAllRoutines(userId))
    }

    @Operation(summary = "루틴 수정")
    @PutMapping("/{id}")
    fun updateRoutine(
        @AuthenticationPrincipal jwt: Jwt,
        @PathVariable id: UUID,
        @Valid @RequestBody request: UpdateRoutineRequest
    ): ResponseEntity<RoutineDtoResponse> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.ok(routineService.updateRoutine(userId, id, request))
    }

    @Operation(summary = "루틴 삭제")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteRoutine(
        @AuthenticationPrincipal jwt: Jwt,
        @PathVariable id: UUID
    ) {
        val userId = UUID.fromString(jwt.subject)
        routineService.deleteRoutine(userId, id)
    }
}