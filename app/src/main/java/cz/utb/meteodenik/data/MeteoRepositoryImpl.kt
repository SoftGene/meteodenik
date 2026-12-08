package cz.utb.meteodenik.data

import cz.utb.meteodenik.data.local.MestoDao
import cz.utb.meteodenik.data.local.MestoEntity
import cz.utb.meteodenik.data.local.naEntity
import cz.utb.meteodenik.data.local.naModel
import cz.utb.meteodenik.data.remote.GeoApi
import cz.utb.meteodenik.data.remote.MeteoApi
import cz.utb.meteodenik.data.remote.naModel
import cz.utb.meteodenik.model.MestoSPocasim
import cz.utb.meteodenik.model.NalezeneMesto
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class MeteoRepositoryImpl @Inject constructor(
    private val mestoDao: MestoDao,
    private val meteoApi: MeteoApi,
    private val geoApi: GeoApi
) : MeteoRepository {

    override val mestaSPocasi: Flow<List<MestoSPocasim>> =
        mestoDao.sledujMesta().map { seznam ->
            withContext(Dispatchers.IO) {
                seznam.map { mesto ->
                    val posledni = mestoDao.posledniZaznam(mesto.id)?.naModel()
                    MestoSPocasim(
                        mesto = mesto.naModel(),
                        pocasi = posledni
                    )
                }
            }
        }

    override suspend fun obnovVsechnaPocasi(): VysledekSite<Unit> = withContext(Dispatchers.IO) {
        bezpecneVolani {
            val seznamMest = emptyList<MestoEntity>()
            coroutineScope {
                seznamMest.map { mestoEntity ->
                    async {
                        val zaznam = meteoApi.aktualniPocasi(
                            sirka = mestoEntity.sirka,
                            delka = mestoEntity.delka
                        ).naModel()
                        mestoDao.vlozZaznam(zaznam.naEntity(mestoEntity.id))
                    }
                }.awaitAll()
            }
            Unit
        }
    }

    override suspend fun hledejMesta(dotaz: String): VysledekSite<List<NalezeneMesto>> =
        withContext(Dispatchers.IO) {
            bezpecneVolani {
                geoApi.hledejMesta(dotaz).results.map { it.naModel() }
            }
        }

    override suspend fun pridejMesto(nalezene: NalezeneMesto) {
        withContext(Dispatchers.IO) {
            mestoDao.vlozMesto(
                MestoEntity(
                    nazev = nalezene.nazev,
                    sirka = nalezene.sirka,
                    delka = nalezene.delka
                )
            )
        }
    }
}