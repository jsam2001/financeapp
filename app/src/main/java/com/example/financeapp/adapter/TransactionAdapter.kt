package com.example.financeapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.financeapp.data.entities.TransactionEntity
import com.example.financeapp.databinding.ItemTransactionBinding
import java.text.SimpleDateFormat
import java.util.*

class TransactionAdapter(private val onClick: (TransactionEntity) -> Unit) :
    ListAdapter<TransactionEntity, TransactionAdapter.VH>(DIFF) {

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<TransactionEntity>() {
            override fun areItemsTheSame(oldItem: TransactionEntity, newItem: TransactionEntity) = oldItem.id == newItem.id
            override fun areContentsTheSame(oldItem: TransactionEntity, newItem: TransactionEntity) = oldItem == newItem
        }
    }

    inner class VH(private val vb: ItemTransactionBinding) : RecyclerView.ViewHolder(vb.root) {
        fun bind(tx: TransactionEntity) {
            vb.tvTitle.text = tx.title
            vb.tvCategory.text = tx.category ?: "-"
            vb.tvAmount.text = String.format("%.2f", tx.amount)
            vb.tvType.text = tx.type
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            vb.tvDate.text = sdf.format(Date(tx.date))
            vb.root.setOnClickListener { onClick(tx) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(ItemTransactionBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(getItem(position))
}
