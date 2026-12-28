import java.time.LocalDateTime

/*
 * 『오브젝트』 1장 실습: 소극장 입장
 * 책과 해설을 보지 않고 평소 스타일대로 먼저 구현한다.
 *
 * [배경]
 * 연극이나 음악회를 공연하는 작은 소극장이 홍보 이벤트를 열었습니다.
 * 추첨으로 선정된 관람객에게는 공연을 무료로 관람할 수 있는 초대장을 미리 발송했습니다.
 * 드디어 공연 날이 되었고, 초대장을 들고 온 이벤트 당첨자와 표를 구매하려는 일반 관람객을
 * 모두 입장시켜야 합니다.
 *
 * [도메인 구성 요소]
 * - 초대장 (Invitation): 공연을 관람할 수 있는 초대 일자(when)를 가집니다.
 * - 티켓 (Ticket): 공연 관람에 필요하며, 가격(fee)을 가집니다.
 * - 가방 (Bag): 관람객이 소지품을 보관하는 용도로 들고 옵니다.
 *   보관할 수 있는 소지품은 초대장, 현금, 티켓 세 가지뿐입니다.
 *     - 이벤트 당첨자는 초기에 초대장과 현금을 함께 보관합니다.
 *     - 일반 관람객은 초기에 초대장 없이 현금만 보관합니다.
 *     - 가방이 생성되는 시점에 위 두 가지 상태 제약이 지켜지도록 구현합니다.
 * - 관람객 (Audience): 소지품을 보관하기 위해 가방을 소지합니다.
 * - 매표소 (TicketOffice): 판매하거나 교환해 줄 티켓 목록과 판매 금액(현금)을 보관합니다.
 * - 판매원 (TicketSeller): 자신이 일하는 매표소에서 초대장을 티켓으로 교환해 주거나 티켓을 판매합니다.
 * - 소극장 (Theater): 관람객을 입장시킵니다.
 *
 * [비즈니스 규칙: 입장 절차]
 * 1. 공연을 관람하려는 모든 관람객은 티켓을 소지해야 입장할 수 있습니다.
 * 2. 이벤트 당첨 관람객 (초대장 보유)
 *     - 초대장을 티켓으로 교환받아 소지한 뒤 입장합니다.
 *     - 현금 지불은 발생하지 않습니다.
 * 3. 일반 관람객 (초대장 미보유)
 *     - 티켓 가격만큼 현금을 지불하고 티켓을 받아 입장합니다.
 *     - 관람객의 현금은 티켓 가격만큼 차감되고, 매표소의 판매 금액은 티켓 가격만큼 증가합니다.
 *
 * [구현 지시사항]
 * - 권장 언어: Java 또는 Kotlin
 * - 별도의 프레임워크나 DB 없이 순수 객체와 메모리 상태로 구현합니다.
 * - 매표소에서 티켓을 꺼낼 때는 보유한 티켓 목록의 첫 번째 티켓을 꺼내는 것으로 단순화해도 됩니다.
 * - 아래 두 가지 시나리오가 정상 동작하는지 단위 테스트(또는 실행 코드)로 검증합니다.
 *
 * 시나리오 A (초대장 보유 관람객 입장)
 *     - 관람객이 티켓을 보유하게 됩니다.
 *     - 관람객 현금과 매표소 판매 금액은 변하지 않습니다.
 *     - 매표소 티켓은 1장 줄어듭니다.
 *
 * 시나리오 B (일반 관람객 입장)
 *     - 관람객이 티켓을 보유하게 됩니다.
 *     - 관람객 현금은 티켓 가격만큼 감소합니다.
 *     - 매표소 판매 금액은 티켓 가격만큼 증가합니다.
 *     - 매표소 티켓은 1장 줄어듭니다.
 */

fun main() {
    // 시나리오 A: 초대장 보유 관람객
    verifyEnter(
        name = "시나리오 A",
        bag = Bag(cash = 10000, invitation = Invitation(eventDateTime = LocalDateTime.now())),
        expectedPayment = 0
    )

    // 시나리오 B: 일반 관람객
    verifyEnter(
        name = "시나리오 B",
        bag = Bag(cash = 10000),
        expectedPayment = 1000
    )

    // 판매 실패: 현금이 부족하거나 티켓이 없으면 아무것도 바뀌지 않아야 한다
    verifyReject(name = "현금 부족", bag = Bag(cash = 500), totalTicketSize = 20)
    verifyReject(name = "매진", bag = Bag(cash = 10000), totalTicketSize = 0)
}

private fun verifyEnter(name: String, bag: Bag, expectedPayment: Int) {
    val ticketOffice = TicketOffice(totalTicketSize = 20, ticketFee = 1000)
    val theater = Theater(seller = TicketSeller(ticketOffice = ticketOffice))

    val audienceCash = bag.getCash()
    val officeCash = ticketOffice.getCash()
    val ticketSize = ticketOffice.getRemainedTicketSize()

    theater.enterAudience(audience = Audience(bag = bag))

    check(bag.hasTicket()) { "$name: 관람객이 티켓을 보유해야 함" }
    checkEquals("$name 관람객 현금", audienceCash - expectedPayment, bag.getCash())
    checkEquals("$name 판매 금액", officeCash + expectedPayment, ticketOffice.getCash())
    checkEquals("$name 남은 티켓", ticketSize - 1, ticketOffice.getRemainedTicketSize())

    println("$name 통과")
}

private fun verifyReject(name: String, bag: Bag, totalTicketSize: Int) {
    val ticketOffice = TicketOffice(totalTicketSize = totalTicketSize, ticketFee = 1000)
    val theater = Theater(seller = TicketSeller(ticketOffice = ticketOffice))

    val audienceCash = bag.getCash()

    theater.enterAudience(audience = Audience(bag = bag))

    check(!bag.hasTicket()) { "$name: 관람객이 티켓을 보유하면 안 됨" }
    checkEquals("$name 관람객 현금", audienceCash, bag.getCash())
    checkEquals("$name 판매 금액", 0, ticketOffice.getCash())
    checkEquals("$name 남은 티켓", totalTicketSize, ticketOffice.getRemainedTicketSize())

    println("$name 통과")
}

private fun checkEquals(label: String, expected: Int, actual: Int) {
    check(expected == actual) { "$label: 기대 $expected, 실제 $actual" }
}
