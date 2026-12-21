package kr.ac.kumoh.s20230815.w26w14_backend.domain.routines.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.OffsetDateTime
import java.util.*

@Entity
@Table(name = "Routines")
class Routines (
    @Id
    val id: UUID = UUID.randomUUID(),
    val createdAt: OffsetDateTime = OffsetDateTime.now(),
    val userId: UUID,
    var days: String,
    var name: String,

    @Column(columnDefinition = "TEXT")
    var description: String
)