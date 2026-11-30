package com.ferran.approomcotxesitractors.llistatTractors

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.ferran.approomcotxesitractors.Repositori
import com.ferran.approomcotxesitractors.data.Cotxe

class llistarTractorsViewModel:ViewModel() {

    //HAuria de ser MutableLiveData!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
    private var _llistat_tractors: LiveData<List<Cotxe>>?=null
    val llistat_tractors: LiveData<List<Cotxe>>?
        get()=_llistat_tractors


    //funció obtenirTractors

    fun llistar_tractors(context: Context) {
        _llistat_tractors = Repositori.obtenirCotxes(context)
    }

}