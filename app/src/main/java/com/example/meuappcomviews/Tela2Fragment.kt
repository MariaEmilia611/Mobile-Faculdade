package com.example.meuappcomviews

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.meuappcomviews.databinding.FragmentTela2Binding

class Tela2Fragment : Fragment() {
    private var _binding: FragmentTela2Binding? = null
    private val binding get() = _binding!!
    private val args: Tela2FragmentArgs by navArgs()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTela2Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.textViewNomeRecebido.text = "Nome recebido: ${args.nome}"

        binding.buttonProximo2.setOnClickListener {
            val email = binding.editTextEmail.text.toString()
            if (email.isNotBlank()) {
                val action = Tela2FragmentDirections.actionTela2FragmentToTela3Fragment(args.nome, email)
                findNavController().navigate(action)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}