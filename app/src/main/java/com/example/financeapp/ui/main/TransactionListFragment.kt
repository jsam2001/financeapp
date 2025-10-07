package com.example.financeapp.ui.main

import android.content.Context
import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.financeapp.adapter.TransactionAdapter
import com.example.financeapp.databinding.FragmentTransactionListBinding
import com.example.financeapp.viewmodel.TransactionViewModel
import kotlinx.coroutines.flow.collectLatest

class TransactionListFragment : Fragment() {
    private var _binding: FragmentTransactionListBinding? = null
    private val binding get() = _binding!!
    private val txVM: TransactionViewModel by viewModels()
    private lateinit var adapter: TransactionAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTransactionListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val prefs = requireActivity().getSharedPreferences("finance_prefs", Context.MODE_PRIVATE)
        val userId = prefs.getInt("user_id", -1)
        txVM.setUserId(userId)

        adapter = TransactionAdapter { tx ->
            val action = TransactionListFragmentDirections.actionListToDetail(tx.id)
            findNavController().navigate(action)
        }
        binding.recycler.adapter = adapter

        txVM.transactions.observe(viewLifecycleOwner) { list ->
            adapter.submitList(list)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
