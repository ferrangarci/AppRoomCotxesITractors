package com.ferran.approomcotxesitractors.afegirCotxe

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.ferran.approomcotxesitractors.Repositori
import com.ferran.approomcotxesitractors.data.Cotxe
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class afegirCotxeViewModel:ViewModel() {

    //funció cridar repositori fegir cotxes
    fun nouCotxe(context: Context, any: Int, combustible: String, marca: String, cavalls: Int) {
        val hora = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())
        val cotxeVM = Cotxe(any, combustible, marca, cavalls, hora)
        Repositori.inserirCotxe(context, cotxeVM)
    }
}