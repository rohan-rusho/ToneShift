package com.aappultra56projihhmyroh.toneshift.ui.home

import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.aappultra56projihhmyroh.toneshift.R
import com.aappultra56projihhmyroh.toneshift.data.local.AppDatabase
import com.aappultra56projihhmyroh.toneshift.data.remote.RewriteApi
import com.aappultra56projihhmyroh.toneshift.data.repository.ToneRepository
import com.aappultra56projihhmyroh.toneshift.databinding.FragmentHomeBinding
import com.aappultra56projihhmyroh.toneshift.ui.ViewModelFactory
import com.aappultra56projihhmyroh.toneshift.ui.main.MainViewModel
import com.aappultra56projihhmyroh.toneshift.ui.results.ResultsActivity
import com.google.android.material.chip.Chip
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MainViewModel by viewModels {
        val database = AppDatabase.getDatabase(requireContext())
        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.example.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        val api = retrofit.create(RewriteApi::class.java)
        ViewModelFactory(ToneRepository(api, database.rewriteDao()))
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupUI()
        observeViewModel()
    }

    private fun setupUI() {
        binding.etInput.setOnFocusChangeListener { _, hasFocus ->
            binding.vInputFocusLine.visibility = if (hasFocus) View.VISIBLE else View.GONE
            performHapticFeedback()
        }

        binding.etInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                viewModel.setInputText(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        val tones = mapOf(
            "Professional" to binding.chipProfessional,
            "Casual" to binding.chipCasual,
            "Friendly" to binding.chipFriendly,
            "Empathetic" to binding.chipEmpathetic,
            "Urgent" to binding.chipUrgent,
            "Poetic" to binding.chipPoetic
        )
        tones.forEach { (tone, chip) ->
            chip.setOnCheckedChangeListener { _, isChecked ->
                if (isChecked) {
                    viewModel.toggleTone(tone)
                    performHapticFeedback()
                }
            }
        }

        binding.toggleGroupIntensity.addOnButtonCheckedListener { _, checkedId, isChecked ->
            if (isChecked) {
                val intensity = when (checkedId) {
                    R.id.btnSubtle -> "Subtle"
                    R.id.btnBalanced -> "Balanced"
                    R.id.btnHigh -> "High"
                    else -> "Balanced"
                }
                viewModel.setIntensity(intensity)
                performHapticFeedback()
            }
        }

        binding.btnGenerate.setOnClickListener {
            if (binding.etInput.text.isNotEmpty()) {
                viewModel.generateRewrite()
                performHapticFeedback()
            }
        }

        binding.btnApplyAutoFix.setOnClickListener {
            viewModel.applyAutoFix()
            performHapticFeedback()
        }
    }

    private fun observeViewModel() {
        viewModel.inputText.observe(viewLifecycleOwner) { text ->
            if (binding.etInput.text.toString() != text) {
                binding.etInput.setText(text)
            }
        }

        viewModel.vocabularySpectrum.observe(viewLifecycleOwner) { score ->
            binding.layoutProgress.root.post {
                val progressView = binding.layoutProgress.root.findViewById<View>(R.id.vProgress)
                val params = progressView.layoutParams as android.widget.FrameLayout.LayoutParams
                params.width = (binding.layoutProgress.root.width * (score / 100f)).toInt()
                progressView.layoutParams = params
            }
        }

        viewModel.quickTip.observe(viewLifecycleOwner) { tip ->
            binding.root.findViewById<android.widget.TextView>(R.id.tvQuickTip).text = tip
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.btnGenerate.isEnabled = !isLoading
            binding.btnGenerate.text = if (isLoading) "TRANSFORMING..." else "GENERATE REWRITE"
        }

        viewModel.rewriteResults.observe(viewLifecycleOwner) { results ->
            if (results.isNotEmpty()) {
                val intent = Intent(requireContext(), ResultsActivity::class.java).apply {
                    putParcelableArrayListExtra("RESULTS", ArrayList(results))
                }
                startActivity(intent)
            }
        }
    }

    private fun performHapticFeedback() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val vibratorManager = requireContext().getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
            val vibrator = vibratorManager.defaultVibrator
            vibrator.vibrate(VibrationEffect.createPredefined(VibrationEffect.EFFECT_CLICK))
        } else {
            @Suppress("DEPRECATION")
            val vibrator = requireContext().getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
            vibrator.vibrate(50)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
