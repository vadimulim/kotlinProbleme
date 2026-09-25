package com.example.mathtasks.ui.task3

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.mathtasks.R
import com.example.mathtasks.databinding.FragmentTask3Binding
import com.example.mathtasks.utils.ValidationUtils

class Task3Fragment : Fragment() {

    private var _binding: FragmentTask3Binding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTask3Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }

        binding.btnFindRoot.setOnClickListener {
            findSmallestRoot()
        }
    }

    private fun findSmallestRoot() {
        binding.tilA.error = null
        binding.tilB.error = null
        binding.tilC.error = null

        val strA = binding.etA.text?.toString()?.trim().orEmpty()
        val strB = binding.etB.text?.toString()?.trim().orEmpty()
        val strC = binding.etC.text?.toString()?.trim().orEmpty()

        var isValid = true

        val a = strA.toDoubleOrNull()
        if (strA.isEmpty()) {
            binding.tilA.error = getString(R.string.error_empty_field)
            isValid = false
        } else if (a == null) {
            binding.tilA.error = getString(R.string.error_invalid_number)
            isValid = false
        }

        val b = strB.toDoubleOrNull()
        if (strB.isEmpty()) {
            binding.tilB.error = getString(R.string.error_empty_field)
            isValid = false
        } else if (b == null) {
            binding.tilB.error = getString(R.string.error_invalid_number)
            isValid = false
        }

        val c = strC.toDoubleOrNull()
        if (strC.isEmpty()) {
            binding.tilC.error = getString(R.string.error_empty_field)
            isValid = false
        } else if (c == null) {
            binding.tilC.error = getString(R.string.error_invalid_number)
            isValid = false
        }

        if (!isValid || a == null || b == null || c == null) {
            binding.cardResult.visibility = View.GONE
            return
        }

        val resultText = when (val res = ValidationUtils.solveBiquadraticSmallestRoot(a, b, c)) {
            is ValidationUtils.BiquadraticResult.Success -> {
                val formattedMin = ValidationUtils.formatNumber(res.minRoot)
                val formattedAll = res.allRoots.joinToString(", ") { ValidationUtils.formatNumber(it) }
                "Наименьший корень: $formattedMin\n(Все корня: $formattedAll)"
            }
            is ValidationUtils.BiquadraticResult.NoRealRoots -> {
                "Действительных корней нет."
            }
            is ValidationUtils.BiquadraticResult.InfiniteRoots -> {
                "Уравнение вида 0 = 0: бесконечно много корней."
            }
        }

        binding.tvResult.text = resultText
        binding.cardResult.visibility = View.VISIBLE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
