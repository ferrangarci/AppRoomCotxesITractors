package com.ferran.approomcotxesitractors.llistatTractors

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.ferran.approomcotxesitractors.R
import com.ferran.approomcotxesitractors.data.Tractor

class TractorAdapter(private val mList: List<Tractor>) : RecyclerView.Adapter<TractorAdapter.ViewHolder>() {

    // create new views
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        // inflates the card_view_design view
        // that is used to hold list item
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.cardview_cotxe, parent, false)

        return ViewHolder(view)
    }

    // binds the list items to a view
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val tractor = mList[position]

        holder.textViewMarcaTractor.text = tractor.marca
        holder.textViewCombustibleTractor.text = tractor.combustible
        holder.textViewAnyTractor.text = tractor.any.toString()
        holder.textViewCavallsTractor.text = tractor.cavalls.toString()
        holder.textViewHoraTractor.text = tractor.hora
    }

    // return the number of the items in the list
    override fun getItemCount(): Int {
        return mList.size
    }

    // Holds the views for adding it to image and text
    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val textViewMarcaTractor: TextView = itemView.findViewById(R.id.textViewMarca)
        val textViewCavallsTractor: TextView = itemView.findViewById(R.id.textViewCavalls)
        val textViewAnyTractor: TextView = itemView.findViewById(R.id.textViewAny)
        val textViewCombustibleTractor: TextView = itemView.findViewById(R.id.textViewCombustible)
        val textViewHoraTractor: TextView = itemView.findViewById(R.id.textViewHora)
    }
}