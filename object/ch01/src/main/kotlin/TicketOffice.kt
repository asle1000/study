class TicketOffice(
    val totalTicketSize: Int,
    val ticketFee: Int
) {
    private var cash: Int = 0

    private val ticketList: MutableList<Ticket> = (1..totalTicketSize).map {
        Ticket(fee = ticketFee)
    }.toMutableList()

    fun minusCash(spendCash: Int) {
        cash -= spendCash
    }

    private fun plusCash(spendCash: Int) {
        cash += spendCash
    }

    fun inquiryTicket(): Ticket? {
        return ticketList.firstOrNull()
    }

    fun issueTicket(ticket: Ticket, paidAmount: Int): Boolean {
        val completed = ticketList.remove(ticket)

        if(completed) {
            plusCash(spendCash = paidAmount)
        }

        return completed
    }

    fun getCash(): Int = cash

    fun getRemainedTicketSize(): Int = ticketList.size
}
