class Audience(private val bag: Bag) {

    fun buy(ticket: Ticket): Int = bag.hold(ticket = ticket)
}
