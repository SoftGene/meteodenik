package cz.utb.meteodenik.ui.mesta

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.utb.meteodenik.data.MeteoRepository
import cz.utb.meteodenik.model.NalezeneMesto
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MestaViewModel @Inject constructor(
    private val savedStateHandle: SavedStateHandle,
    private val repozitar: MeteoRepository
) : ViewModel() {

    private val VYBRANE_ID_KLIC = "vybrane_mesto_id"

    val uiState: StateFlow<MestaUiState> = repozitar.mestaSPocasi
        .map { seznamMest ->
            MestaUiState(
                mesta = seznamMest,
                vybraneMestoId = savedStateHandle.get<Int>(VYBRANE_ID_KLIC),
                nacitaSe = false,
                duvodSelhani = null
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = MestaUiState(nacitaSe = true)
        )

    fun vyberMesto(id: Int) {
        savedStateHandle[VYBRANE_ID_KLIC] = id
    }

    fun pridejMesto(nalezene: NalezeneMesto) {
        viewModelScope.launch {
            repozitar.pridejMesto(nalezene)
        }
    }

    fun obnovit() {
        viewModelScope.launch {
            repozitar.obnovVsechnaPocasi()
        }
    }
}