package cz.utb.meteodenik.data

import cz.utb.meteodenik.model.MestoSPocasim
import cz.utb.meteodenik.model.NalezeneMesto
import kotlinx.coroutines.flow.Flow

interface MeteoRepository {
    val mestaSPocasi: Flow<List<MestoSPocasim>>
    suspend fun obnovVsechnaPocasi(): VysledekSite<Unit>
    suspend fun hledejMesta(dotaz: String): VysledekSite<List<NalezeneMesto>>
    suspend fun pridejMesto(nalezene: NalezeneMesto)
}