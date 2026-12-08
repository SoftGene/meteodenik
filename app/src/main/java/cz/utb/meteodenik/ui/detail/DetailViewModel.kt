package cz.utb.meteodenik.ui.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import cz.utb.meteodenik.data.local.MestoDao
import cz.utb.meteodenik.data.local.naModel
import cz.utb.meteodenik.model.Mesto
import cz.utb.meteodenik.navigace.Detail
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val mestoDao: MestoDao
) : ViewModel() {

    private val destinace = savedStateHandle.toRoute<Detail>()

    @OptIn(ExperimentalCoroutinesApi::class)
    val mesto: StateFlow<Mesto?> = mestoDao
        .sledujMestoSMerenimi(destinace.mestoId)
        .map { it?.mesto?.naModel() }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = null
        )
}