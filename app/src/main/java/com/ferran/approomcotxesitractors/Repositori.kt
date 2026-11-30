package com.ferran.approomcotxesitractors

import android.content.Context
import androidx.lifecycle.LiveData
import com.ferran.approomcotxesitractors.data.Cotxe
import com.ferran.approomcotxesitractors.data.dataBase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers.IO
import kotlinx.coroutines.launch

class Repositori {
    companion object {
        var repositori_database: dataBase? = null

        //funció per a inicialitzar la BD
        fun initializeDB(context: Context): dataBase {
            return dataBase.getDatabase(context)
        }

        fun inserirCotxe(context: Context, cotxe: Cotxe) {
            repositori_database = initializeDB(context)

            CoroutineScope(IO).launch {
                repositori_database!!.cotxeDao().afegirCotxe(cotxe)
            }
        }

        fun obtenirCotxes(context: Context): LiveData<List<Cotxe>> {
            repositori_database = initializeDB(context)
            return repositori_database!!.cotxeDao().obtenirCotxes()
        }
    }
}