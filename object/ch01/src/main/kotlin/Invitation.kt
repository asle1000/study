import java.time.LocalDateTime

/**
 * 초대장 (Invitation): 공연을 관람할 수 있는 초대 일자(when)를 가집니다.
 *
 * @property eventDateTime
 * @constructor Create empty Invitation
 */
data class Invitation(
    val eventDateTime: LocalDateTime
)
