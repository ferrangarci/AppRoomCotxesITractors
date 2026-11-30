package com.ferran.approomcotxesitractors.afegirTractor

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.ferran.approomcotxesitractors.R
import com.ferran.approomcotxesitractors.databinding.FragmentAfegirTractorBinding


class AfegirTractorFragment : Fragment() {
    private lateinit var binding: FragmentAfegirTractorBinding

    private lateinit var afegirTractorViewmodel:afegirTractorViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = DataBindingUtil.inflate(
            inflater,
            R.layout.fragment_afegir_tractor, container, false
        )

        // Inflate the layout for this fragment
        afegirTractorViewmodel = ViewModelProvider(this).get(afegirTractorViewModel::class.java)

        binding.buttonInsertTractor.setOnClickListener {
            var marca = binding.editTextMarcaTractor.text.toString()
            var any = binding.editTextAnyTractor.text.toString().toIntOrNull()
            var combustible = binding.editTextCombustibleTractor.text.toString()
            var cavalls = binding.editTextCavallsTractor.text.toString().toIntOrNull()
            if (any != null) {
                if (cavalls != null) {
                    afegirTractorViewmodel.nouTractor(
                        requireContext(),
                        any,
                        combustible,
                        marca,
                        cavalls
                    )
                }
            }
        }
        binding.buttonGoToLlistarTractor.setOnClickListener {
            findNavController().navigate(R.id.action_afegirTractorFragment_to_llistatTractorsFragment)
        }
        binding.buttonCotxe.setOnClickListener {
            findNavController().navigate(R.id.action_afegirTractorFragment_to_afegirCotxeFragment)
        }
        return binding.root

    }
}