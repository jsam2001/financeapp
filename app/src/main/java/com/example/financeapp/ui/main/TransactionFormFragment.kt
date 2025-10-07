package com.example.financeapp.ui.main

import android.content.Context
import android.os.Bundle
import android.view.*
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.navArgs
import com.example.financeapp.data.entities.TransactionEntity
import com.example.financeapp.databinding.FragmentTransactionFormBinding
import com.example.financeapp.viewmodel.TransactionViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.lang.NumberFormatException

class TransactionFormFragment : Fragment() {
    private var _binding: FragmentTransactionFormBinding? = null
    private val binding get() = _binding!!
    private val args: TransactionFormFragmentArgs by navArgs()
    private val txVM: TransactionViewModel by viewModels()
    private var editingTx: TransactionEntity? = null
    private var userId: Int = -1

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTransactionFormBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val prefs = requireActivity().getSharedPreferences("finance_prefs", Context.MODE_PRIVATE)
        userId = prefs.getInt("user_id", -1)
        txVM.setUserId(userId)

        // category suggestions
        val catAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1,
            listOf("Comida", "Transporte", "Salud", "Entretenimiento", "Sueldo"))
        binding.etCategory.setAdapter(catAdapter)

        val txId = args.txId
        if (txId > 0) {
            CoroutineScope(Dispatchers.Main).launch {
                val tx = txVM.getById(txId)
                if (tx != null) {
                    editingTx = tx
                    binding.etTitle.setText(tx.title)
                    binding.etAmount.setText(tx.amount.toString())
                    binding.etCategory.setText(tx.category ?: "")
                    binding.etNote.setText(tx.note ?: "")
                    if (tx.type == "INCOME") binding.rbIncome.isChecked = true else binding.rbExpense.isChecked = true
                }
            }
        }

        binding.btnSave.setOnClickListener {
            val title = binding.etTitle.text.toString().trim()
            val amountStr = binding.etAmount.text.toString().trim()
            val category = binding.etCategory.text.toString().trim()
            val note = binding.etNote.text.toString().trim()
            val type = if (binding.rbIncome.isChecked) "INCOME" else "EXPENSE"

            if (title.isEmpty() || amountStr.isEmpty()) {
                Toast.makeText(requireContext(), "Completa título y monto", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val amount = try { amountStr.toDouble() } catch (e: NumberFormatException) {
                Toast.makeText(requireContext(), "Monto inválido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (editingTx == null) {
                val tx = TransactionEntity(userId = userId, title = title, amount = amount, type = type, category = category, note = if (note.isEmpty()) null else note)
                txVM.addTransaction(tx) {
                    requireActivity().runOnUiThread {
                        Toast.makeText(requireContext(), "Guardado", Toast.LENGTH_SHORT).show()
                        requireActivity().onBackPressed()
                    }
                }
            } else {
                val tx = editingTx!!.copy(title = title, amount = amount, type = type, category = category, note = if (note.isEmpty()) null else note)
                txVM.updateTransaction(tx) {
                    requireActivity().runOnUiThread {
                        Toast.makeText(requireContext(), "Actualizado", Toast.LENGTH_SHORT).show()
                        requireActivity().onBackPressed()
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
