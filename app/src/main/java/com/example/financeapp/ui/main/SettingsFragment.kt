package com.example.financeapp.ui.main

import android.content.Context
import android.os.Bundle
import android.view.*
import android.widget.Switch
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.financeapp.databinding.FragmentSettingsBinding

class SettingsFragment : Fragment() {
    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?) =
        FragmentSettingsBinding.inflate(inflater, container, false).also { _binding = it }.root

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.btnLogout.setOnClickListener {
            val prefs = requireActivity().getSharedPreferences("finance_prefs", Context.MODE_PRIVATE)
            prefs.edit().remove("user_id").apply()
            findNavController().navigate(SettingsFragmentDirections.actionSettingsToLoginFragment())
        }

        // Aquí puedes agregar toggles de tema, moneda, notificaciones
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
