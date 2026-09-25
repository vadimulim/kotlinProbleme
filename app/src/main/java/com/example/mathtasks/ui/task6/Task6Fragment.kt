package com.example.mathtasks.ui.task6

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.mathtasks.R
import com.example.mathtasks.databinding.FragmentTask6Binding
import com.example.mathtasks.utils.ValidationUtils
import com.google.android.material.textfield.TextInputLayout

class Task6Fragment : Fragment() {

    private var _binding: FragmentTask6Binding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTask6Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }

        binding.btnCheck.setOnClickListener {
            checkRooks()
        }
    }

    private fun checkRooks() {
        binding.tilXKing.error = null; binding.tilYKing.error = null
        binding.tilXRook1.error = null; binding.tilYRook1.error = null
        binding.tilXRook2.error = null; binding.tilYRook2.error = null

        var isValid = true

        val xKing = parseCoord(binding.etXKing.text?.toString(), binding.tilXKing)
        if (xKing == null) isValid = false

        val yKing = parseCoord(binding.etYKing.text?.toString(), binding.tilYKing)
        if (yKing == null) isValid = false

        val xRook1 = parseCoord(binding.etXRook1.text?.toString(), binding.tilXRook1)
        if (xRook1 == null) isValid = false

        val yRook1 = parseCoord(binding.etYRook1.text?.toString(), binding.tilYRook1)
        if (yRook1 == null) isValid = false

        val xRook2 = parseCoord(binding.etXRook2.text?.toString(), binding.tilXRook2)
        if (xRook2 == null) isValid = false

        val yRook2 = parseCoord(binding.etYRook2.text?.toString(), binding.tilYRook2)
        if (yRook2 == null) isValid = false

        if (!isValid || xKing == null || yKing == null || xRook1 == null || yRook1 == null || xRook2 == null || yRook2 == null) {
            binding.cardResult.visibility = View.GONE
            return
        }

        val threatResult = ValidationUtils.checkChessThreat(xKing, yKing, xRook1, yRook1, xRook2, yRook2)
        binding.tvResult.text = threatResult.description
        binding.cardResult.visibility = View.VISIBLE
    }

    private fun parseCoord(
        text: String?,
        til: TextInputLayout
    ): Int? {
        val str = text?.trim().orEmpty()
        if (str.isEmpty()) {
            til.error = getString(R.string.error_empty_field)
            return null
        }
        val value = str.toIntOrNull()
        if (value == null) {
            til.error = getString(R.string.error_invalid_number)
            return null
        }
        if (value !in 1..8) {
            til.error = getString(R.string.error_coord_range)
            return null
        }
        return value
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
