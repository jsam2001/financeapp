package com.example.financeapp.ui.auth

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.financeapp.databinding.FragmentLoginBinding
import com.example.financeapp.viewmodel.AuthState
import kotlinx.coroutines.flow.collectLatest
import androidx.fragment.app.viewModels
import com.example.financeapp.viewmodel.AuthViewModel

class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!
    private val authVM: AuthViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val pw = binding.etPassword.text.toString()
            if (email.isEmpty() || pw.isEmpty()) {
                Toast.makeText(requireContext(), "Completa los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            authVM.login(email, pw)
        }

        binding.tvRegister.setOnClickListener {
            findNavController().navigate(LoginFragmentDirections.actionLoginToRegister())
        }

        lifecycleScope.launchWhenStarted {
            authVM.authState.collectLatest { state ->
                when (state) {
                    is AuthState.Error -> Toast.makeText(requireContext(), state.message, Toast.LENGTH_SHORT).show()
                    is AuthState.LoggedIn -> {
                        // save user id in prefs
                        val prefs = requireActivity().getSharedPreferences("finance_prefs", Context.MODE_PRIVATE)
                        prefs.edit().putInt("user_id", state.userId).apply()
                        // set user id for TransactionViewModel (via MainActivity or dashboard)
                        findNavController().navigate(LoginFragmentDirections.actionLoginToDashboard())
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
