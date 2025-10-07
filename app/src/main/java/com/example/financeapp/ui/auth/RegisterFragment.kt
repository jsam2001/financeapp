package com.example.financeapp.ui.auth

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.financeapp.databinding.FragmentRegisterBinding
import com.example.financeapp.viewmodel.AuthState
import com.example.financeapp.viewmodel.AuthViewModel
import kotlinx.coroutines.flow.collectLatest
import androidx.fragment.app.viewModels

class RegisterFragment : Fragment() {
    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!
    private val authVM: AuthViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentRegisterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.btnRegister.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val pw = binding.etPassword.text.toString()
            if (name.isEmpty() || email.isEmpty() || pw.length < 4) {
                Toast.makeText(requireContext(), "Revisa los datos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            authVM.register(name, email, pw)
        }

        lifecycleScope.launchWhenStarted {
            authVM.authState.collectLatest { state ->
                when (state) {
                    is AuthState.Error -> Toast.makeText(requireContext(), state.message, Toast.LENGTH_SHORT).show()
                    is AuthState.Registered -> {
                        Toast.makeText(requireContext(), "Registrado correctamente", Toast.LENGTH_SHORT).show()
                        findNavController().navigate(RegisterFragmentDirections.actionRegisterToLogin())
                    }
                    else -> {}
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
