package com.aappultra56projihhmyroh.toneshift.ui.results

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.aappultra56projihhmyroh.toneshift.databinding.ActivityResultsBinding
import com.aappultra56projihhmyroh.toneshift.domain.model.RewriteResult

import androidx.activity.viewModels
import com.aappultra56projihhmyroh.toneshift.data.local.AppDatabase
import com.aappultra56projihhmyroh.toneshift.data.remote.RewriteApi
import com.aappultra56projihhmyroh.toneshift.data.repository.ToneRepository
import com.aappultra56projihhmyroh.toneshift.ui.ViewModelFactory
import com.aappultra56projihhmyroh.toneshift.ui.main.MainViewModel
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ResultsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultsBinding
    private lateinit var adapter: ResultsAdapter
    
    private val viewModel: MainViewModel by viewModels {
        val database = AppDatabase.getDatabase(this)
        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.example.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        val api = retrofit.create(RewriteApi::class.java)
        ViewModelFactory(ToneRepository(api, database.rewriteDao()))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val results = intent.getParcelableArrayListExtra<RewriteResult>("RESULTS") ?: emptyList<RewriteResult>()
        
        setupRecyclerView(results)
        setupToolbar()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun setupRecyclerView(results: List<RewriteResult>) {
        // Since we are using a single card approach in activity_results.xml, 
        // we update the main views directly instead of using a RecyclerView.
        if (results.isNotEmpty()) {
            val result = results[0]
            binding.tvGeneratedText.text = result.rewrittenText
            binding.tvOriginalText.text = result.originalText
            
            binding.btnCopy.setOnClickListener {
                // TODO: Implement copy logic
            }
            
            binding.btnShare.setOnClickListener {
                // TODO: Implement share logic
            }
            
            binding.btnUseThis.setOnClickListener {
                finish()
            }
        }
    }
}
