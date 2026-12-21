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

@Tag(name = "Routines", description = "운동 루틴 관리 API")
@RestController
@RequestMapping("/api/v1/routines")
class RoutineController(
    private val routineService: RoutineService
) {
    @Operation(summary = "루틴 등록")
    @PostMapping
    fun createRoutine(
        @AuthenticationPrincipal jwt: Jwt,
        @Valid @RequestBody request: CreateRoutineDtoRequest
    ): ResponseEntity<RoutineDtoResponse> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(routineService.createRoutine(userId, request))
    }

    @Operation(summary = "루틴 조회")
    @GetMapping("/{id}")
    fun getRoutine(
        @AuthenticationPrincipal jwt: Jwt,
        @PathVariable id: UUID
    ): ResponseEntity<RoutineDtoResponse> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.ok(routineService.getRoutine(userId, id))
    }

    @Operation(summary = "전체 조회")
    @GetMapping
    fun getAllRoutines(
        @AuthenticationPrincipal jwt: Jwt
    ): ResponseEntity<List<RoutineDtoResponse>> {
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