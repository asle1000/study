/**
 * - 가방 (Bag): 관람객이 소지품을 보관하는 용도로 들고 옵니다.
 *   보관할 수 있는 소지품은 초대장, 현금, 티켓 세 가지뿐입니다.
 *     - 이벤트 당첨자는 초기에 초대장과 현금을 함께 보관합니다.
 *     - 일반 관람객은 초기에 초대장 없이 현금만 보관합니다.
 *     - 가방이 생성되는 시점에 위 두 가지 상태 제약이 지켜지도록 구현합니다.
 *
 * @property invitation
 * @property cash
 * @constructor Create empty Bag
 */
class Bag(
    private val cash: Int,
    private val invitation: Invitation? = null,
) {
    private var _cash: Int = cash
    private var _ticket: Ticket? = null
    private var _invitation: Invitation? = invitation

    private fun hasInvitation(): Boolean = (_invitation != null)

    fun hasTicket(): Boolean = (_ticket != null)

    fun hold(ticket: Ticket): Int {
        if (hasInvitation()) {
            spendInvitation()
            setTicket(ticket = ticket)
            return 0
        }

        minusCash(spendCash = ticket.fee)
        setTicket(ticket = ticket)
        return ticket.fee
    }

    private fun spendInvitation() {
        _invitation = null
    }

    private fun setTicket(ticket: Ticket) {
        _ticket = ticket
    }

    fun getCash(): Int = _cash

    fun getTicket(): Ticket? = _ticket

    private fun minusCash(spendCash: Int) {
        if(_cash < spendCash) throw Exception("보유 현금이 부족")
        _cash -= spendCash
    }
}
