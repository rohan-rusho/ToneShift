package com.aappultra56projihhmyroh.toneshift.ui.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import com.aappultra56projihhmyroh.toneshift.databinding.FragmentSettingsBinding

class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupUI()
    }

    private fun setupUI() {
        binding.switchHaptics.setOnCheckedChangeListener { _, isChecked ->
            // Handle haptics preference if needed
        }

        binding.tvManageProfile.setOnClickListener {
            // Navigate to profile management
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
