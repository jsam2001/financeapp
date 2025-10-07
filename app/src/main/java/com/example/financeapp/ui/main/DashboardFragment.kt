package com.example.financeapp.ui.main

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.findNavController
import com.example.financeapp.R
import com.example.financeapp.databinding.FragmentDashboardBinding
import com.example.financeapp.viewmodel.TransactionViewModel

class DashboardFragment : Fragment() {
    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!
    private val txVM: TransactionViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Establecer el usuario actual
        val prefs = requireActivity().getSharedPreferences("finance_prefs", Context.MODE_PRIVATE)
        val userId = prefs.getInt("user_id", 1) // valor por defecto 1
        txVM.setUserId(userId)

        // Observa las transacciones
        txVM.transactions.observe(viewLifecycleOwner) { list ->
            var income = 0.0
            var expense = 0.0
            list.forEach {
                if (it.type == "INCOME") income += it.amount
                else expense += it.amount
            }

            val balance = income - expense
            binding.tvBalance.text = String.format("%.2f", balance)
            binding.tvIncome.text = String.format("%.2f", income)
            binding.tvExpense.text = String.format("%.2f", expense)
        }

        binding.btnAddQuick.setOnClickListener {
            val action = DashboardFragmentDirections.actionGlobalTransactionFormFragment(txId = -1)
            requireActivity().findNavController(R.id.nav_host_fragment).navigate(action)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
