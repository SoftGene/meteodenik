package cz.utb.meteodenik.data.local

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "zaznamy",
    foreignKeys = [
        ForeignKey(
            entity = MestoEntity::class,
            parentColumns = ["id"],
            childColumns = ["mestoId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("mestoId")]
)
data class ZaznamEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val mestoId: Int,
    val teplotaC: Double,
    val vlhkostProcent: Int,
    val rychlostVetruKmh: Double,
    val stav: String,
    val casMs: Long
)