class Theater {
    val seller: TicketSeller = TicketSeller()

    fun enterAudience(audience: Audience) {
        val result = seller.sell(audience = audience)

        if(result) {
            println("판매 완료")
        } else {
            println("판매 실패")
        }
    }
}
