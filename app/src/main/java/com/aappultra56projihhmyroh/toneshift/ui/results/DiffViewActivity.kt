package com.aappultra56projihhmyroh.toneshift.ui.results

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.aappultra56projihhmyroh.toneshift.databinding.ActivityDiffViewBinding
import com.aappultra56projihhmyroh.toneshift.util.DiffUtils

class DiffViewActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDiffViewBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDiffViewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val originalText = intent.getStringExtra("EXTRA_ORIGINAL") ?: ""
        val rewrittenText = intent.getStringExtra("EXTRA_REWRITTEN") ?: ""

        // Using getHighlightedDiff from our DiffUtils
        binding.tvDetailedDiff.text = DiffUtils.getHighlightedDiff(originalText, rewrittenText)

        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }
}
