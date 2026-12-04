package newsfeed

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.currentTime
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class NewsFeedTest {

    private fun TestScope.sumber(gagalPadaId: Int? = null) =
        SumberBerita(gagalPadaId = gagalPadaId, io = StandardTestDispatcher(testScheduler))

    @Test
    fun beritaMasukSetiapDuaDetik() = runTest {
        val berita = sumber().aliranBerita(3).toList()
        assertEquals(listOf(1, 2, 3), berita.map { it.id })
        assertEquals(6000, currentTime)
    }

    @Test
    fun detailDimuatParalelDenganAsync() = runTest {
        val feed = NewsFeed(sumber(), PelacakBaca())
        val detail = feed.muatDetail(BERITA_CONTOH[0].copy(id = 4))
        assertEquals(700, currentTime)
        assertEquals(3, detail.jumlahKomentar)
        assertTrue(detail.isi.contains("#4"))
    }

    @Test
    fun filterHanyaKategoriPilihanDanFormatBenar() = runTest {
        val pelacak = PelacakBaca()
        val hasil = NewsFeed(sumber(), pelacak)
            .beritaPilihan(setOf(Kategori.TEKNOLOGI, Kategori.PENDIDIKAN))
            .toList()
        assertEquals(5, hasil.size)
        assertTrue(hasil.all { it.startsWith("[TEKNOLOGI]") || it.startsWith("[PENDIDIKAN]") })
        assertTrue(hasil.first().startsWith("[TEKNOLOGI] #1 ITERA luncurkan"))
        assertEquals(5, pelacak.jumlahDibaca.value)
    }

    @Test
    fun stateFlowTidakMenghitungBeritaYangSamaDuaKali() {
        val pelacak = PelacakBaca()
        pelacak.tandaiDibaca(1)
        pelacak.tandaiDibaca(1)
        pelacak.tandaiDibaca(2)
        assertEquals(2, pelacak.jumlahDibaca.value)
        assertEquals(setOf(1, 2), pelacak.idDibaca.value)
        pelacak.reset()
        assertEquals(0, pelacak.jumlahDibaca.value)
    }

    @Test
    fun errorDitangkapOlehCatch() = runTest {
        val pelacak = PelacakBaca()
        val hasil = NewsFeed(sumber(gagalPadaId = 4), pelacak)
            .beritaPilihan(Kategori.entries.toSet())
            .toList()
        assertEquals(4, hasil.size)
        assertEquals("!! Gagal memuat berita: koneksi ke server berita terputus", hasil.last())
        assertEquals(3, pelacak.jumlahDibaca.value)
    }
}
