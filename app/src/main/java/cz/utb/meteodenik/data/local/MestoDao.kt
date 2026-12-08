package cz.utb.meteodenik.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface MestoDao {
    @Query("SELECT * FROM mesta ORDER BY id ASC")
    fun sledujMesta(): Flow<List<MestoEntity>>

    @Query("SELECT * FROM mesta WHERE id = :id LIMIT 1")
    suspend fun podleId(id: Int): MestoEntity?

    @Transaction
    @Query("SELECT * FROM mesta WHERE id = :id LIMIT 1")
    fun sledujMestoSMerenimi(id: Int): Flow<MestoSMerenimi?>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun vlozMesto(mesto: MestoEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun vlozZaznam(zaznam: ZaznamEntity): Long

    @Query("SELECT * FROM zaznamy WHERE mestoId = :mestoId ORDER BY casMs DESC LIMIT 1")
    suspend fun posledniZaznam(mestoId: Int): ZaznamEntity?
}