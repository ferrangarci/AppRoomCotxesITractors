package com.ferran.approomcotxesitractors.llistatTractors

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.ferran.approomcotxesitractors.R
import com.ferran.approomcotxesitractors.afegirCotxe.afegirCotxeViewModel
import com.ferran.approomcotxesitractors.data.Cotxe
import com.ferran.approomcotxesitractors.databinding.FragmentLlistatCotxesBinding
import com.ferran.approomcotxesitractors.databinding.FragmentLlistatTractorsBinding

class LlistatTractorsFragment : Fragment() {

    private lateinit var binding: FragmentLlistatTractorsBinding

    private lateinit var llistarViewModel: llistarTractorsViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = DataBindingUtil.inflate(
            inflater,
            R.layout.fragment_llistat_tractors, container, false
        )

        llistarViewModel = ViewModelProvider(this).get(llistarTractorsViewModel::class.java)
        llistarViewModel.llistar_tractors(requireContext())
        binding.recyclerViewTractors.layoutManager = LinearLayoutManager(requireContext())

        llistarViewModel.llistat_tractors?.observe(viewLifecycleOwner, Observer { tractorLlistat ->
            binding.recyclerViewTractors.adapter = TractorAdapter(tractorLlistat)
        })


        binding.buttonTornar.setOnClickListener {
            findNavController().navigate(R.id.action_llistatTractorsFragment_to_afegirTractorFragment)
        }
        return binding.root
    }
}