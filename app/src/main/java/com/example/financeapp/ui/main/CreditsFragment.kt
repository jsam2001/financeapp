package com.example.financeapp.ui.main

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import com.example.financeapp.databinding.FragmentCreditsBinding

class CreditsFragment : Fragment() {
    private var _binding: FragmentCreditsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?) =
        FragmentCreditsBinding.inflate(inflater, container, false).also { _binding = it }.root

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.tvStudentName.text = "Nombre: Juan Sebastían "
        binding.tvStudentCourse.text = "Curso: Ingeniería En Sistemas "
        binding.tvStudentInfo.text = "Descripción: App de finanzas"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
