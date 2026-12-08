package cz.utb.meteodenik.data.local

import androidx.room.TypeConverter
import cz.utb.meteodenik.model.StavPocasi

class Prevodniky {
    @TypeConverter
    fun zStavu(stav: StavPocasi): String = stav.name

    @TypeConverter
    fun naStav(hodnota: String): StavPocasi =
        runCatching { StavPocasi.valueOf(hodnota) }.getOrDefault(StavPocasi.NEZNAMY)
}