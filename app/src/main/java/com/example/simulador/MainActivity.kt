package com.example.simulador

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.example.simulador.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Dados para o spinner
        val items = listOf("masculino", "feminino")

        // Configurando o adapter
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, items)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.Spinner.adapter = adapter

        binding.buttonCalcular.setOnClickListener {
            val sexoSelecionado = binding.Spinner.selectedItem as String
            val idade = binding.editTextIdade.text.toString().toLongOrNull()

            if (idade != null) {
                val idadeAposentadoria = if (sexoSelecionado.trim() == "masculino") 65 else 62
                val resultado = idadeAposentadoria - idade

                if (resultado > 0) {
                    binding.textviewResultado.text =
                        "Faltam $resultado anos para você se aposentar"
                } else if (resultado == 0L) {
                    binding.textviewResultado.text =
                        "Você já pode se aposentar neste ano!"
                } else {
                    binding.textviewResultado.text =
                        "Você já poderia ter se aposentado há ${-resultado} anos"
                }
            } else {
                binding.textviewResultado.text = "Informe uma idade válida"
            }
        }
    }
}
