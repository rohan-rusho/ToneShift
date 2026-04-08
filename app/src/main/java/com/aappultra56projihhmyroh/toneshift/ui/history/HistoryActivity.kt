package com.aappultra56projihhmyroh.toneshift.ui.history

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.aappultra56projihhmyroh.toneshift.data.local.AppDatabase
import com.aappultra56projihhmyroh.toneshift.data.remote.RewriteApi
import com.aappultra56projihhmyroh.toneshift.data.repository.ToneRepository
import com.aappultra56projihhmyroh.toneshift.databinding.ActivityHistoryBinding
import com.aappultra56projihhmyroh.toneshift.ui.ViewModelFactory
import com.aappultra56projihhmyroh.toneshift.ui.results.ResultsAdapter
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class HistoryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHistoryBinding
    private val viewModel: HistoryViewModel by viewModels {
        val database = AppDatabase.getDatabase(this)
        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.example.com/") // Placeholder
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        val api = retrofit.create(RewriteApi::class.java)
        ViewModelFactory(ToneRepository(api, database.rewriteDao()))
    }

    private lateinit var adapter: ResultsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
        observeViewModel()
    }

    private fun setupUI() {
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        adapter = ResultsAdapter(emptyList()) { result ->
            viewModel.toggleFavorite(result)
        }
        binding.rvHistory.layoutManager = LinearLayoutManager(this)
        binding.rvHistory.adapter = adapter
    }

    private fun observeViewModel() {
        viewModel.history.observe(this) { historyList ->
            adapter.updateData(historyList)
            binding.tvEmpty.visibility = if (historyList.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
        }
    }
}
