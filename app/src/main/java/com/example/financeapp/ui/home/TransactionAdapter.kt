package com.example.financeapp.ui.home

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.financeapp.R
import com.example.financeapp.data.entities.TransactionEntity
import com.example.financeapp.databinding.ItemTransactionBinding
import java.text.SimpleDateFormat
import java.util.*

class TransactionAdapter(
    private var transactions: List<TransactionEntity>
) : RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder>() {

    inner class TransactionViewHolder(val binding: ItemTransactionBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TransactionViewHolder {
        val binding = ItemTransactionBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return TransactionViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TransactionViewHolder, position: Int) {
        val transaction = transactions[position]
        holder.binding.apply {
            tvTitle.text = transaction.title
            tvCategory.text = transaction.category ?: "Sin categoría"
            tvType.text = transaction.type
            tvAmount.text = "$${String.format("%.2f", transaction.amount)}"
            tvAmount.setTextColor(
                if (transaction.type == "INCOME")
                    root.context.getColor(R.color.teal_700)
                else
                    root.context.getColor(R.color.expense_red)
            )

            // Formatear fecha (asumiendo timestamp en millis)
            val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            tvDate.text = sdf.format(Date(transaction.date ?: System.currentTimeMillis()))
        }
    }

    override fun getItemCount(): Int = transactions.size

    fun updateData(newTransactions: List<TransactionEntity>) {
        transactions = newTransactions
        notifyDataSetChanged()
    }
}
