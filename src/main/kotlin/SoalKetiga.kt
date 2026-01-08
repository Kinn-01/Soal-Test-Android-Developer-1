package org.example

data class ShareRevenueResult(
    val netUntukResto: Int,
    val shareUntukOjol: Int
)

fun hitungShareRevenue(
    hargaSebelumMarkup: Int,
    markupPersen: Int,
    sharePersen: Int
): ShareRevenueResult {

    val hargaSetelahMarkup =
        hargaSebelumMarkup + (hargaSebelumMarkup * markupPersen / 100)

    val shareOjol = hargaSetelahMarkup * sharePersen / 100
    val netResto = hargaSetelahMarkup - shareOjol

    return ShareRevenueResult(
        netUntukResto = netResto,
        shareUntukOjol = shareOjol
    )
}

val result3 = hitungShareRevenue(10000, 20, 20)

fun main() {
    println("Net Untuk Resto: ${result3.netUntukResto}")
    println("Share Untuk Ojol: ${result3.shareUntukOjol}")
}