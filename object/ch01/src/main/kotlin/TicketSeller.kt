/**
 * 판매원 (TicketSeller): 자신이 일하는 매표소에서 초대장을 티켓으로 교환해 주거나 티켓을 판매합니다.
 *
 * @constructor Create empty Ticket seller
 */
class TicketSeller {
    val ticketOffice = TicketOffice(totalTicketSize = 20, ticketFee = 1000)

    fun sell(audience: Audience): Boolean {
        val ticket = ticketOffice.inquiryTicket()

        if(ticket == null) {
            println("티켓 구매 실패 - 수량 부족")
            return false
        }

        val hasInvitation = audience.hasInvitation()

        try {
            audience.buy(ticket = ticket)
        }catch (e: Exception) {
            println("티켓 구매 실패 - ${e.message ?: "불명"}")
            return false
        }

        return ticketOffice.issueTicket(ticket = ticket, hasInvitation = hasInvitation)
    }
}
