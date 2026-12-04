package newsfeed

import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    val pilihan = setOf(Kategori.TEKNOLOGI, Kategori.PENDIDIKAN)
    val pelacak = PelacakBaca()
    val feed = NewsFeed(SumberBerita(gagalPadaId = 9), pelacak)

    println("=== News Feed Simulator ===")
    println("Kategori dipilih: ${pilihan.joinToString { it.label }}")
    println("Berita baru masuk setiap 2 detik")
    println()

    val pantauJumlah = launch {
        pelacak.jumlahDibaca.collect { println(">> Jumlah berita dibaca: $it") }
    }

    val mulai = System.currentTimeMillis()
    feed.beritaPilihan(
        kategori = pilihan,
        catatMasuk = { println("-- masuk #${it.id} (${it.kategori.label})") }
    ).collect { teks ->
        println(teks)
        println()
    }

    delay(50)
    pantauJumlah.cancel()

    val detik = (System.currentTimeMillis() - mulai) / 1000.0
    println("Selesai dalam $detik detik, total berita dibaca: ${pelacak.jumlahDibaca.value}")
}
