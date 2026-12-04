package newsfeed

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext

class SumberBerita(
    private val jeda: Long = 2000L,
    private val gagalPadaId: Int? = null,
    private val io: CoroutineDispatcher = Dispatchers.IO
) {
    fun aliranBerita(jumlah: Int = BERITA_CONTOH.size): Flow<Berita> = flow {
        for (i in 0 until jumlah) {
            delay(jeda)
            val berita = BERITA_CONTOH[i % BERITA_CONTOH.size].copy(id = i + 1)
            if (berita.id == gagalPadaId) {
                throw IllegalStateException("koneksi ke server berita terputus")
            }
            emit(berita)
        }
    }

    suspend fun ambilIsi(id: Int): String = withContext(io) {
        delay(700)
        "Ringkasan lengkap berita #$id sudah dimuat dari server."
    }

    suspend fun ambilJumlahKomentar(id: Int): Int = withContext(io) {
        delay(500)
        (id * 7) % 25
    }
}
