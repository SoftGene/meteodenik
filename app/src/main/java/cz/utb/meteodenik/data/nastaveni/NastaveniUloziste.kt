package cz.utb.meteodenik.data.nastaveni

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "nastaveni")

enum class JednotkaTeploty {
    CELSIA,
    FAHRENHEITA
}

interface Nastaveni {
    val jednotkaTeploty: Flow<JednotkaTeploty>
    suspend fun nastavJednotku(jednotka: JednotkaTeploty)
}

class NastaveniUloziste(
    private val context: Context
) : Nastaveni {

    private val KLICE_JEDNOTKA = stringPreferencesKey("jednotka_teploty")

    override val jednotkaTeploty: Flow<JednotkaTeploty> = context.dataStore.data.map { prefs ->
        val hodnota = prefs[KLICE_JEDNOTKA]
        runCatching { JednotkaTeploty.valueOf(hodnota ?: "") }
            .getOrDefault(JednotkaTeploty.CELSIA)
    }

    override suspend fun nastavJednotku(jednotka: JednotkaTeploty) {
        context.dataStore.edit { prefs ->
            prefs[KLICE_JEDNOTKA] = jednotka.name
        }
    }
}