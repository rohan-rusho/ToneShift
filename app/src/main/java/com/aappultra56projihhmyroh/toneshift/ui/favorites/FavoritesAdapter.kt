package com.aappultra56projihhmyroh.toneshift.ui.favorites

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.aappultra56projihhmyroh.toneshift.databinding.ItemSavedRewriteBinding
import com.aappultra56projihhmyroh.toneshift.domain.model.RewriteResult

class FavoritesAdapter(
    private var results: List<RewriteResult>,
    private val onFavoriteClick: (RewriteResult) -> Unit
) : RecyclerView.Adapter<FavoritesAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemSavedRewriteBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemSavedRewriteBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val result = results[position]
        with(holder.binding) {
            tvToneBadge.text = "${result.tone.uppercase()} TONE"
            tvOriginalSnippet.text = "\"${result.originalText}\""
            tvRewrittenSnippet.text = "\"${result.rewrittenText}\""
            
            // For the mockup, we can use a placeholder for title if it doesn't exist in model
            tvTitle.text = if (result.rewrittenText.length > 20) 
                result.rewrittenText.substring(0, 20) + "..." 
            else result.rewrittenText

            btnFavorite.setOnClickListener {
                onFavoriteClick(result)
            }

            btnCopy.setOnClickListener {
                val clipboard = it.context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                val clip = ClipData.newPlainText("Rewritten Text", result.rewrittenText)
                clipboard.setPrimaryClip(clip)
                Toast.makeText(it.context, "Copied to clipboard", Toast.LENGTH_SHORT).show()
            }

            btnShare.setOnClickListener {
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, result.rewrittenText)
                }
                it.context.startActivity(Intent.createChooser(intent, "Share via"))
            }
        }
    }

    override fun getItemCount() = results.size

    fun updateData(newResults: List<RewriteResult>) {
        results = newResults
        notifyDataSetChanged()
    }
}
