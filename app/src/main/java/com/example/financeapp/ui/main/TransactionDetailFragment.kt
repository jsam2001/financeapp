package com.example.financeapp.ui.main

import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.financeapp.data.entities.TransactionEntity
import com.example.financeapp.databinding.FragmentTransactionDetailBinding
import com.example.financeapp.viewmodel.TransactionViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class TransactionDetailFragment : Fragment() {
    private var _binding: FragmentTransactionDetailBinding? = null
    private val binding get() = _binding!!
    private val args: TransactionDetailFragmentArgs by navArgs()
    private val txVM: TransactionViewModel by viewModels()

    private var currentTx: TransactionEntity? = null

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTransactionDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val id = args.txId
        if (id <= 0) {
            Toast.makeText(requireContext(), "Movimiento no válido", Toast.LENGTH_SHORT).show()
            return
        }
        CoroutineScope(Dispatchers.Main).launch {
            val tx = txVM.getById(id)
            if (tx != null) {
                currentTx = tx
                binding.tvTitle.text = tx.title
                binding.tvAmount.text = String.format("%.2f", tx.amount)
                binding.tvType.text = tx.type
                binding.tvCategory.text = tx.category ?: "-"
                binding.tvNote.text = tx.note ?: "-"
                binding.tvDate.text = java.text.SimpleDateFormat("yyyy-MM-dd").format(java.util.Date(tx.date))
            }
        }

        binding.btnDelete.setOnClickListener {
            currentTx?.let { tx ->
                txVM.deleteTransaction(tx) {
                    requireActivity().runOnUiThread {
                        Toast.makeText(requireContext(), "Eliminado", Toast.LENGTH_SHORT).show()
                        findNavController().popBackStack()
                    }
                }
            }
        }

        binding.btnEdit.setOnClickListener {
            val action = TransactionDetailFragmentDirections
                .actionGlobalTransactionFormFragment(currentTx?.id ?: -1)
            findNavController().navigate(action)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
