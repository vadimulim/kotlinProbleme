package com.example.mathtasks.ui.menu

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.mathtasks.R
import com.example.mathtasks.databinding.FragmentMenuBinding

class MenuFragment : Fragment() {

    private var _binding: FragmentMenuBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMenuBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.cardTask1.setOnClickListener {
            findNavController().navigate(R.id.action_menuFragment_to_task1Fragment)
        }
        binding.cardTask2.setOnClickListener {
            findNavController().navigate(R.id.action_menuFragment_to_task2Fragment)
        }
        binding.cardTask3.setOnClickListener {
            findNavController().navigate(R.id.action_menuFragment_to_task3Fragment)
        }
        binding.cardTask4.setOnClickListener {
            findNavController().navigate(R.id.action_menuFragment_to_task4Fragment)
        }
        binding.cardTask5.setOnClickListener {
            findNavController().navigate(R.id.action_menuFragment_to_task5Fragment)
        }
        binding.cardTask6.setOnClickListener {
            findNavController().navigate(R.id.action_menuFragment_to_task6Fragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
