package com.example.meuappcomviews // Mude para seu pacote

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import com.example.meuappcomviews.databinding.FragmentTela3Binding

class Tela3Fragment : Fragment() {
    private var _binding: FragmentTela3Binding? = null
    private val binding get() = _binding!!
    private val args: Tela3FragmentArgs by navArgs()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTela3Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.textViewNomeFinal.text = "Nome: ${args.nome}"
        binding.textViewEmailFinal.text = "E-mail: ${args.email}"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}