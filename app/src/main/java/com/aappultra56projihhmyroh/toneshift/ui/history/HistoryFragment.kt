package com.aappultra56projihhmyroh.toneshift.ui.history

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.aappultra56projihhmyroh.toneshift.data.local.AppDatabase
import com.aappultra56projihhmyroh.toneshift.data.remote.RewriteApi
import com.aappultra56projihhmyroh.toneshift.data.repository.ToneRepository
import com.aappultra56projihhmyroh.toneshift.databinding.FragmentHistoryBinding
import com.aappultra56projihhmyroh.toneshift.ui.ViewModelFactory
import com.aappultra56projihhmyroh.toneshift.ui.results.ResultsAdapter
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class HistoryFragment : Fragment() {

    private var _binding: FragmentHistoryBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HistoryViewModel by viewModels {
        val database = AppDatabase.getDatabase(requireContext())
        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.example.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        val api = retrofit.create(RewriteApi::class.java)
        ViewModelFactory(ToneRepository(api, database.rewriteDao()))
    }

    private lateinit var adapter: HistoryAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupUI()
        observeViewModel()
    }

    private fun setupUI() {
        adapter = HistoryAdapter(emptyList()) { result ->
            // Navigate to results activity to show full details if needed
            val intent = android.content.Intent(requireContext(), com.aappultra56projihhmyroh.toneshift.ui.results.ResultsActivity::class.java).apply {
                putParcelableArrayListExtra("RESULTS", arrayListOf(result))
            }
            startActivity(intent)
        }
        binding.rvHistory.layoutManager = LinearLayoutManager(requireContext())
        binding.rvHistory.adapter = adapter
    }

    private fun observeViewModel() {
        viewModel.history.observe(viewLifecycleOwner) { historyList ->
            adapter.updateData(historyList)
            binding.tvEmpty.visibility = if (historyList.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
