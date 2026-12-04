package newsfeed

import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach

class NewsFeed(
    private val sumber: SumberBerita,
    private val pelacak: PelacakBaca
) {
    suspend fun muatDetail(berita: Berita): DetailBerita = coroutineScope {
        val isi = async { sumber.ambilIsi(berita.id) }
        val komentar = async { sumber.ambilJumlahKomentar(berita.id) }
        DetailBerita(berita, isi.await(), komentar.await())
    }

    fun beritaPilihan(
        kategori: Set<Kategori>,
        jumlah: Int = BERITA_CONTOH.size,
        catatMasuk: (Berita) -> Unit = {}
    ): Flow<String> =
        sumber.aliranBerita(jumlah)
            .onEach { catatMasuk(it) }
            .filter { it.kategori in kategori }
            .map { muatDetail(it) }
            .onEach { pelacak.tandaiDibaca(it.berita.id) }
            .map { it.tampilan() }
            .catch { emit("!! Gagal memuat berita: ${it.message}") }
}
