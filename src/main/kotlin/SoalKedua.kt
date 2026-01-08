package org.example

data class DiskonResult(
    val totalDiskon: Int,
    val totalHargaSetelahDiskon: Int
)

fun hitungDiskonBertingkat(
    discounts: IntArray,
    totalSebelumDiskon: Int
): DiskonResult {

    var hargaSekarang = totalSebelumDiskon
    var totalDiskon = 0

    for (diskon in discounts) {
        val potongan = hargaSekarang * diskon / 100
        totalDiskon += potongan
        hargaSekarang -= potongan
    }

    return DiskonResult(
        totalDiskon = totalDiskon,
        totalHargaSetelahDiskon = hargaSekarang
    )
}

val result2 = hitungDiskonBertingkat(
    intArrayOf(20, 10),
    100000
)

fun main() {
    println("Total Diskon: ${result2.totalDiskon}")
    println("Total Harga Setelah Diskon: ${result2.totalHargaSetelahDiskon}")
}