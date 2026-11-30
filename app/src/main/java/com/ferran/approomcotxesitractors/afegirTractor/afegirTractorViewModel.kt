package com.ferran.approomcotxesitractors.afegirTractor

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.ferran.approomcotxesitractors.Repositori
import com.ferran.approomcotxesitractors.data.Cotxe
import com.ferran.approomcotxesitractors.data.Tractor
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class afegirTractorViewModel:ViewModel() {

    //funció cridar repositori fegir cotxes
    fun nouTractor(context: Context, any: Int, combustible: String, marca: String, cavalls: Int) {
        val hora = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())
        val tractorVM = Tractor(any, combustible, marca, cavalls, hora)
        Repositori.inserirTractor(context, tractorVM)
    }
}