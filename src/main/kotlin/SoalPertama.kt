package org.example

data class PajakResult(
    val netSales: Int,
    val pajakRp: Int
)

fun hitungPajak(total: Int, persenPajak: Int): PajakResult {
    val pajakDecimal = persenPajak / 100.0
    val netSales = (total / (1 + pajakDecimal)).toInt()
    val pajakRp = total - netSales

    return PajakResult(
        netSales = netSales,
        pajakRp = pajakRp
    )
}
val result = hitungPajak(22000, 10)

fun main() {
    println("Net Sales: ${result.netSales}")
    println("Pajak Rp: ${result.pajakRp}")
}