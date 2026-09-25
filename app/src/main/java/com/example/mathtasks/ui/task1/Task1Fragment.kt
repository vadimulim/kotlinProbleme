package com.example.mathtasks.ui.task1

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.mathtasks.R
import com.example.mathtasks.databinding.FragmentTask1Binding
import com.example.mathtasks.utils.ValidationUtils

class Task1Fragment : Fragment() {

    private var _binding: FragmentTask1Binding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTask1Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }

        binding.btnCalculate.setOnClickListener {
            calculate()
        }
    }

    private fun calculate() {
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

        val resultText = when (val res = ValidationUtils.solveQuadratic(a, b, c)) {
            is ValidationUtils.QuadraticResult.TwoRoots -> {
                val formattedD = ValidationUtils.formatNumber(res.d)
                "Уравнение имеет 2 корня (D = $formattedD)"
            }
            is ValidationUtils.QuadraticResult.OneRoot -> {
                val formattedD = ValidationUtils.formatNumber(res.d)
                "Уравнение имеет 1 корень (D = $formattedD)"
            }
            is ValidationUtils.QuadraticResult.ZeroRoots -> {
                val formattedD = ValidationUtils.formatNumber(res.d)
                "Уравнение не имеет корней (D = $formattedD)"
            }
            is ValidationUtils.QuadraticResult.LinearOneRoot -> {
                "Уравнение не квадратное (a = 0). Существует 1 корень линейного уравнения."
            }
            is ValidationUtils.QuadraticResult.InfiniteRoots -> {
                "Уравнение вида 0 = 0: бесконечно много решений."
            }
            is ValidationUtils.QuadraticResult.LinearNoRoots -> {
                "Уравнение вида c = 0 (c != 0): нет решений."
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
