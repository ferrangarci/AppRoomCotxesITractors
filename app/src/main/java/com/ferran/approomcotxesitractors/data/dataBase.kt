package com.ferran.approomcotxesitractors.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [Cotxe::class, Tractor::class],
    version = 1,
    exportSchema = false
)
abstract class dataBase : RoomDatabase(){

    abstract fun cotxeDao() : CotxeDAO
    abstract fun tractorDao() : TractorDAO

    companion object {

        @Volatile
        private var INSTANCE: dataBase? = null

        fun getDatabase(context: Context): dataBase {
            // if the INSTANCE is not null, then return it,
            // if it is, then create the database
            if (INSTANCE == null) {
                synchronized(this) {
                    // Pass the database to the INSTANCE
                    INSTANCE = buildDatabase(context)
                }
            }
            // Return database.
            return INSTANCE!!
        }

        private fun buildDatabase(context: Context): dataBase {
            return Room.databaseBuilder(
                context.applicationContext,
                dataBase::class.java,
                "cotxes_database"
            )
                .addCallback(DatabaseCallback())
                .build()
        }

        // Classe interna per gestionar la creació inicial
        private class DatabaseCallback : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)

                // S'executa NOMÉS la primera vegada que es crea la BDD al mòbil
                INSTANCE?.let { database ->
                    CoroutineScope(Dispatchers.IO).launch {
                        populateDatabase(database.cotxeDao())
                    }
                }
            }

            suspend fun populateDatabase(tascaDao: CotxeDAO) {
                // Dades inicials d'exemple
                val dadesInicials = listOf(
                    Cotxe(any = 2022, combustible = "Gasolina", marca = "Seat León", cavalls = 150, hora = "09:52:22"),
                    Cotxe(any = 2021, combustible = "Dièsel", marca = "Volkswagen Golf", cavalls = 115, hora = "09:52:22"),
                    Cotxe(any = 2023, combustible = "Híbrid", marca = "Toyota Corolla", cavalls = 140, hora = "09:52:22"),
                    Cotxe(any = 2024, combustible = "Elèctric", marca = "Tesla Model 3", cavalls = 283, hora = "09:52:22"),
                    Cotxe(any = 2019, combustible = "Gasolina", marca = "Ford Focus", cavalls = 125, hora = "09:52:22"),
                    Cotxe(any = 2020, combustible = "Dièsel", marca = "Audi A3", cavalls = 150, hora = "09:52:22"),
                    Cotxe(any = 2023, combustible = "Híbrid", marca = "Hyundai Tucson", cavalls = 230, hora = "09:52:22"),
                    Cotxe(any = 2018, combustible = "Gasolina", marca = "Peugeot 208", cavalls = 110, hora = "09:52:22")
                )

                tascaDao.insertAll(dadesInicials)
            }
        }
    }
}
