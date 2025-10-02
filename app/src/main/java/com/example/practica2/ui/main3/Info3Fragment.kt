package com.example.practica2.ui.main3

import android.os.Bundle
import android.widget.Toast
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.practica2.databinding.FragmentInfo3Binding


class InfoFragment3 : Fragment() {

    private var _binding: FragmentInfo3Binding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentInfo3Binding.inflate(inflater, container, false)

        binding.checkTeeth.setOnCheckedChangeListener { _, isChecked ->
            if (!isChecked) {
                Toast.makeText(requireContext(), "Es importante que sepas de esto😔", Toast.LENGTH_SHORT).show()
            }
        }

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
