package com.example.mathtasks.ui.task4

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.mathtasks.R
import com.example.mathtasks.databinding.FragmentTask4Binding
import com.example.mathtasks.utils.ValidationUtils

class Task4Fragment : Fragment() {

    private var _binding: FragmentTask4Binding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTask4Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }

        binding.btnDetermine.setOnClickListener {
            determineAge()
        }
    }

    private fun determineAge() {
        binding.tilAge.error = null

        val strAge = binding.etAge.text?.toString()?.trim().orEmpty()
        if (strAge.isEmpty()) {
            binding.tilAge.error = getString(R.string.error_empty_field)
            binding.cardResult.visibility = View.GONE
            return
        }

        val age = strAge.toIntOrNull()
        if (age == null) {
            binding.tilAge.error = getString(R.string.error_invalid_number)
            binding.cardResult.visibility = View.GONE
            return
        }

        if (age !in 1..199) {
            binding.tilAge.error = getString(R.string.error_age_range)
            binding.cardResult.visibility = View.GONE
            return
        }

        val result = ValidationUtils.formatAge(age)
        binding.tvResult.text = result
        binding.cardResult.visibility = View.VISIBLE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
