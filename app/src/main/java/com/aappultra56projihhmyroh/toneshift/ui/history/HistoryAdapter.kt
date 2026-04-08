package com.aappultra56projihhmyroh.toneshift.ui.history

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.aappultra56projihhmyroh.toneshift.databinding.ItemHistoryCardBinding
import com.aappultra56projihhmyroh.toneshift.domain.model.RewriteResult
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class HistoryAdapter(
    private var results: List<RewriteResult>,
    private val onItemClick: (RewriteResult) -> Unit
) : RecyclerView.Adapter<HistoryAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemHistoryCardBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemHistoryCardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val result = results[position]
        with(holder.binding) {
            chipTone.text = result.tone
            tvExcerpt.text = result.rewrittenText
            
            val sdf = SimpleDateFormat("HH:mm", Locale.getDefault())
            tvTimestamp.text = sdf.format(Date(result.timestamp))

            root.setOnClickListener {
                onItemClick(result)
            }
        }
    }

    override fun getItemCount() = results.size

    fun updateData(newResults: List<RewriteResult>) {
        results = newResults
        notifyDataSetChanged()
    }
}
