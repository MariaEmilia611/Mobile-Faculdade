package com.example.meuappcomviews // Mude para seu pacote

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.meuappcomviews.databinding.FragmentTela1Binding

class Tela1Fragment : Fragment() {
    private var _binding: FragmentTela1Binding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTela1Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.buttonProximo1.setOnClickListener {
            val nome = binding.editTextNome.text.toString()
            if (nome.isNotBlank()) {
                val action = Tela1FragmentDirections.actionTela1FragmentToTela2Fragment(nome)
                findNavController().navigate(action)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}