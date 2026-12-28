class Audience(private val bag: Bag) {

    fun hasInvitation(): Boolean {
        return bag.hasInvitation()
    }

    fun buy(ticket: Ticket) {
        if (bag.hasInvitation()) {
            bag.spendInvitation()
            bag.setTicket(ticket = ticket)
        } else {
            bag.minusCash(spendCash = ticket.fee)
            bag.setTicket(ticket = ticket)
        }
    }
}
