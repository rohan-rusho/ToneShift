package com.aappultra56projihhmyroh.toneshift.ui.results

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.aappultra56projihhmyroh.toneshift.R
import com.aappultra56projihhmyroh.toneshift.databinding.ItemResultCardBinding
import com.aappultra56projihhmyroh.toneshift.domain.model.RewriteResult
import com.aappultra56projihhmyroh.toneshift.util.DiffUtils

class ResultsAdapter(
    private var results: List<RewriteResult>,
    private val onFavoriteClick: ((RewriteResult) -> Unit)? = null
) : RecyclerView.Adapter<ResultsAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemResultCardBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemResultCardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val result = results[position]
        with(holder.binding) {
            tvToneLabel.text = result.tone
            tvRewrittenText.text = result.rewrittenText
            
            val diffSpannable = DiffUtils.getHighlightedDiff(result.originalText, result.rewrittenText)
            tvDiffView.text = diffSpannable

            btnDiffToggle.setOnClickListener {
                val intent = Intent(it.context, DiffViewActivity::class.java).apply {
                    putExtra("EXTRA_ORIGINAL", result.originalText)
                    putExtra("EXTRA_REWRITTEN", result.rewrittenText)
                }
                it.context.startActivity(intent)
            }

            // Handle actions (Copy, Share)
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

            updateFavoriteIcon(holder, result.isFavorite)
            btnFavorite.setOnClickListener {
                result.isFavorite = !result.isFavorite
                updateFavoriteIcon(holder, result.isFavorite)
                onFavoriteClick?.invoke(result)
            }
        }
    }

    private fun updateFavoriteIcon(holder: ViewHolder, isFavorite: Boolean) {
        holder.binding.btnFavorite.setImageResource(
            if (isFavorite) R.drawable.ic_favorite else R.drawable.ic_favorite_border
        )
    }

    override fun getItemCount() = results.size

    fun updateData(newResults: List<RewriteResult>) {
        results = newResults
        notifyDataSetChanged()
    }
}
