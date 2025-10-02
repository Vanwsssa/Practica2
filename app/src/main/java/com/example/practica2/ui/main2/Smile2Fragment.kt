package com.example.practica2.ui.main2

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import androidx.fragment.app.Fragment
import com.example.practica2.MainActivity3
import com.example.practica2.R
import com.example.practica2.databinding.FragmentSmile2Binding

class SmileFragment2 : Fragment() {

    private var _binding: FragmentSmile2Binding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSmile2Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Cargar animación
        val anim = AnimationUtils.loadAnimation(requireContext(), R.anim.fade_slide_up)

        // Aplicar animación a la imagen y al texto
        binding.imageSmile.startAnimation(anim)
        binding.textSmile.startAnimation(anim)

        // Click en la imagen para abrir MainActivity3
        binding.imageSmile.setOnClickListener {
            val intent = Intent(requireContext(), MainActivity3::class.java)
            startActivity(intent)
            requireActivity().overridePendingTransition(
                R.anim.slide_in_right,  // animación de entrada
                R.anim.slide_out_left   // animación de salida
            )
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
