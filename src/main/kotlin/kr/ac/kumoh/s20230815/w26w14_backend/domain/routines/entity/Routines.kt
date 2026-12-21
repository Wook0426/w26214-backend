package kr.ac.kumoh.s20230815.w26w14_backend.domain.routines.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.OffsetDateTime
import java.util.*
// 캡슐화 = domain = 내가 테이블과 연결하겠다
@Entity //entity어노테이션 선언시 테이블과 자동 매핑
@Table(name = "Routines") //매핑할 테이블 설정
class Routines (
    @Id //자동 할당 number - pk
    val id: UUID = UUID.randomUUID(),
    val createdAt: OffsetDateTime = OffsetDateTime.now(),
    val userId: UUID,
    var days: String,
    var name: String,

    @Column(columnDefinition = "TEXT")
    var description: String
)