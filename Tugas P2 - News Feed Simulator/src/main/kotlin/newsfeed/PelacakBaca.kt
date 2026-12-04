package newsfeed

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class PelacakBaca {
    private val _jumlahDibaca = MutableStateFlow(0)
    val jumlahDibaca: StateFlow<Int> = _jumlahDibaca.asStateFlow()

    private val _idDibaca = MutableStateFlow<Set<Int>>(emptySet())
    val idDibaca: StateFlow<Set<Int>> = _idDibaca.asStateFlow()

    fun tandaiDibaca(id: Int) {
        if (id in _idDibaca.value) return
        _idDibaca.update { it + id }
        _jumlahDibaca.update { it + 1 }
    }

    fun reset() {
        _idDibaca.value = emptySet()
        _jumlahDibaca.value = 0
    }
}
