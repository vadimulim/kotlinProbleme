package com.example.mathtasks.ui.task2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.mathtasks.R
import com.example.mathtasks.databinding.FragmentTask2Binding
import com.example.mathtasks.utils.ValidationUtils

class Task2Fragment : Fragment() {

    private var _binding: FragmentTask2Binding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTask2Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }

        binding.btnGetResult.setOnClickListener {
            getGradeResult()
        }
    }

    private fun getGradeResult() {
        binding.tilGrade.error = null

        val strGrade = binding.etGrade.text?.toString()?.trim().orEmpty()
        if (strGrade.isEmpty()) {
            binding.tilGrade.error = getString(R.string.error_empty_field)
            binding.cardResult.visibility = View.GONE
            return
        }

        val grade = strGrade.toIntOrNull()
        if (grade == null) {
            binding.tilGrade.error = getString(R.string.error_invalid_number)
            binding.cardResult.visibility = View.GONE
            return
        }

        val notation = ValidationUtils.getGradeNotation(grade)
        if (notation == null) {
            binding.tilGrade.error = getString(R.string.error_grade_range)
            binding.cardResult.visibility = View.GONE
            return
        }

        binding.tvResult.text = notation
        binding.cardResult.visibility = View.VISIBLE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
