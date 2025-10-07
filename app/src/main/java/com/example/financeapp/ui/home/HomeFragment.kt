package com.example.financeapp.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.financeapp.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Acciones de cada botón
        binding.btnInvestments.setOnClickListener {
            Toast.makeText(requireContext(), "Ir a Inversiones", Toast.LENGTH_SHORT).show()
            // Navegación a InversionesFragment
        }

        binding.btnMovements.setOnClickListener {
            Toast.makeText(requireContext(), "Ir a Movimientos", Toast.LENGTH_SHORT).show()
            // Navegación a MovimientosFragment
        }

        binding.btnPockets.setOnClickListener {
            Toast.makeText(requireContext(), "Ir a Bolsillos", Toast.LENGTH_SHORT).show()
            // Navegación a BolsillosFragment
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
