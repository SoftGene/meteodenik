package cz.utb.meteodenik.di

import android.content.Context
import androidx.room.Room
import cz.utb.meteodenik.data.local.MestoDao
import cz.utb.meteodenik.data.local.MeteoDatabaze
import cz.utb.meteodenik.data.nastaveni.Nastaveni
import cz.utb.meteodenik.data.nastaveni.NastaveniUloziste
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabazeModul {

    @Provides
    @Singleton
    fun poskytujDatabazi(@ApplicationContext context: Context): MeteoDatabaze =
        Room.databaseBuilder(
            context,
            MeteoDatabaze::class.java,
            "meteo_denik.db"
        ).build()

    @Provides
    fun poskytujMestoDao(databaze: MeteoDatabaze): MestoDao = databaze.mestoDao()

    @Provides
    @Singleton
    fun poskytujNastaveni(@ApplicationContext context: Context): Nastaveni =
        NastaveniUloziste(context)
}