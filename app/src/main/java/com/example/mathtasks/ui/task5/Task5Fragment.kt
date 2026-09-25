package com.example.mathtasks.ui.task5

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.mathtasks.R
import com.example.mathtasks.databinding.FragmentTask5Binding
import com.example.mathtasks.utils.ValidationUtils
import com.google.android.material.textfield.TextInputLayout

class Task5Fragment : Fragment() {

    private var _binding: FragmentTask5Binding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTask5Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }

        binding.btnCalculate.setOnClickListener {
            calculateTravel()
        }
    }

    private fun calculateTravel() {
        binding.tilT1.error = null; binding.tilV1.error = null
        binding.tilT2.error = null; binding.tilV2.error = null
        binding.tilT3.error = null; binding.tilV3.error = null

        var isValid = true

        val t1 = parseDoubleField(binding.etT1.text?.toString(), binding.tilT1, isSpeed = false)
        if (t1 == null) isValid = false

        val v1 = parseDoubleField(binding.etV1.text?.toString(), binding.tilV1, isSpeed = true)
        if (v1 == null) isValid = false

        val t2 = parseDoubleField(binding.etT2.text?.toString(), binding.tilT2, isSpeed = false)
        if (t2 == null) isValid = false

        val v2 = parseDoubleField(binding.etV2.text?.toString(), binding.tilV2, isSpeed = true)
        if (v2 == null) isValid = false

        val t3 = parseDoubleField(binding.etT3.text?.toString(), binding.tilT3, isSpeed = false)
        if (t3 == null) isValid = false

        val v3 = parseDoubleField(binding.etV3.text?.toString(), binding.tilV3, isSpeed = true)
        if (v3 == null) isValid = false

        if (!isValid || t1 == null || v1 == null || t2 == null || v2 == null || t3 == null || v3 == null) {
            binding.cardResult.visibility = View.GONE
            return
        }

        val halfTime = ValidationUtils.timeToHalfDistance(t1, v1, t2, v2, t3, v3)
        val formattedTime = ValidationUtils.formatNumber(halfTime)

        binding.tvResult.text = "$formattedTime ч."
        binding.cardResult.visibility = View.VISIBLE
    }

    private fun parseDoubleField(
        text: String?,
        til: TextInputLayout,
        isSpeed: Boolean
    ): Double? {
        val str = text?.trim().orEmpty()
        if (str.isEmpty()) {
            til.error = getString(R.string.error_empty_field)
            return null
        }
        val valDouble = str.toDoubleOrNull()
        if (valDouble == null) {
            til.error = getString(R.string.error_invalid_number)
            return null
        }
        if (!isSpeed && valDouble < 0) {
            til.error = getString(R.string.error_travel_time)
            return null
        }
        if (isSpeed && valDouble <= 0) {
            til.error = getString(R.string.error_travel_speed)
            return null
        }
        return valDouble
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
