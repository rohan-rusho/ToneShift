package com.aappultra56projihhmyroh.toneshift.ui.favorites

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
import com.aappultra56projihhmyroh.toneshift.databinding.FragmentFavoritesBinding
import com.aappultra56projihhmyroh.toneshift.ui.ViewModelFactory
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class FavoritesFragment : Fragment() {

    private var _binding: FragmentFavoritesBinding? = null
    private val binding get() = _binding!!

    private val viewModel: FavoritesViewModel by viewModels {
        val database = AppDatabase.getDatabase(requireContext())
        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.example.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        val api = retrofit.create(RewriteApi::class.java)
        ViewModelFactory(ToneRepository(api, database.rewriteDao()))
    }

    private lateinit var adapter: FavoritesAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoritesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupUI()
        observeViewModel()
    }

    private fun setupUI() {
        adapter = FavoritesAdapter(emptyList()) { result ->
            viewModel.toggleFavorite(result)
        }
        binding.rvFavorites.layoutManager = LinearLayoutManager(requireContext())
        binding.rvFavorites.adapter = adapter
    }

    private fun observeViewModel() {
        viewModel.favorites.observe(viewLifecycleOwner) { favoriteList ->
            adapter.updateData(favoriteList)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
