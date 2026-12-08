package cz.utb.meteodenik.data.local

import cz.utb.meteodenik.model.Mesto
import cz.utb.meteodenik.model.MeteoZaznam
import cz.utb.meteodenik.model.NalezeneMesto
import cz.utb.meteodenik.model.StavPocasi

fun MestoEntity.naModel(): Mesto = Mesto(
    id = id,
    nazev = nazev,
    sirka = sirka,
    delka = delka
)

fun NalezeneMesto.naEntity(): MestoEntity = MestoEntity(
    nazev = nazev,
    sirka = sirka,
    delka = delka
)

fun ZaznamEntity.naModel(): MeteoZaznam = MeteoZaznam(
    teplotaC = teplotaC,
    vlhkostProcent = vlhkostProcent,
    rychlostVetruKmh = rychlostVetruKmh,
    stav = runCatching { StavPocasi.valueOf(stav) }.getOrDefault(StavPocasi.NEZNAMY)
)

fun MeteoZaznam.naEntity(mestoId: Int, casMs: Long = System.currentTimeMillis()): ZaznamEntity =
    ZaznamEntity(
        mestoId = mestoId,
        teplotaC = teplotaC,
        vlhkostProcent = vlhkostProcent,
        rychlostVetruKmh = rychlostVetruKmh,
        stav = stav.name,
        casMs = casMs
    )