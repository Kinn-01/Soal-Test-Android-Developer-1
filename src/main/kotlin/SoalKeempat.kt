package org.example

data class FinanceIn(
    val id: Int,
    val date: String,
    val amount: Int
)

data class FinanceOut(
    val id: Int,
    val date: String,
    val amount: Int
)

data class FinanceStatement(
    val date: String,
    val amount_in: Int,
    val amount_out: Int,
    val balance: Int
)

fun calculateOpeningBalance(
    uangMasuk: List<FinanceIn>,
    uangKeluar: List<FinanceOut>,
    startDate: String
): Int {
    val masukBefore = uangMasuk
        .filter { it.date < startDate }
        .sumOf { it.amount }

    val keluarBefore = uangKeluar
        .filter { it.date < startDate }
        .sumOf { it.amount }

    return masukBefore - keluarBefore
}


fun generateFinanceStatement(
    uangMasuk: List<FinanceIn>,
    uangKeluar: List<FinanceOut>
): List<FinanceStatement> {

    val allDates = (1..6).map { day ->
        "2021-10-0$day"
    }

    var saldo = calculateOpeningBalance(
        uangMasuk,
        uangKeluar,
        "2021-10-01"
    )

    val result = mutableListOf<FinanceStatement>()

    for (date in allDates) {
        val masuk = uangMasuk
            .filter { it.date == date }
            .sumOf { it.amount }

        val keluar = uangKeluar
            .filter { it.date == date }
            .sumOf { it.amount }

        saldo += masuk - keluar

        result.add(
            FinanceStatement(
                date = date,
                amount_in = masuk,
                amount_out = keluar,
                balance = saldo
            )
        )
    }

    return result
}


val uangMasuk = arrayListOf(
    FinanceIn(1, "2021-09-29", 350000),
    FinanceIn(2, "2021-10-01", 200000),
    FinanceIn(3, "2021-10-03", 300000),
    FinanceIn(4, "2021-10-05", 150000),
)
val uangKeluar = arrayListOf(
    FinanceOut(1, "2021-09-30", 250000),
    FinanceOut(2, "2021-10-02", 100000),
    FinanceOut(3, "2021-10-04", 150000),
    FinanceOut(4, "2021-10-06", 50000),
)

val statement = generateFinanceStatement(uangMasuk, uangKeluar)

fun main() {
    for (s in statement) {
        println("Tanggal: ${s.date}, Masuk: ${s.amount_in}, Keluar: ${s.amount_out}, Saldo: ${s.balance}")
    }
}