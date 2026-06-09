package com.example.meuappandroid

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val botaoPesquisar = findViewById<Button>(R.id.btnPesquisar)
        val botaoLimparCampo = findViewById<Button>(R.id.btnLimparCampo)
        val editNomeFilme = findViewById<EditText>(R.id.editNomeFilme)
        val textoNomeFilme = findViewById<TextView>(R.id.txtNomeFilme)
        val imgFilmeIcon = findViewById<ImageView>(R.id.imgFilmeIcon)

        botaoLimparCampo.setOnClickListener {
            editNomeFilme.text.clear()
        }

        botaoPesquisar.setOnClickListener {
            val editNomeFilmeFormatado = editNomeFilme.text.toString().trim()

            if (editNomeFilmeFormatado.isEmpty()) {
                editNomeFilme.error = "Preencha esse campo"
                editNomeFilme.requestFocus()
            } else {
                textoNomeFilme.text = editNomeFilme.text.toString()
                if (textoNomeFilme.text.toString() == "It") {
                    //Não entendi como funciona o toast :(
                    //Toast.makeText(this, "Operação realizada com sucesso!", Toast.LENGTH_SHORT).show()
                    imgFilmeIcon.setImageResource(R.drawable.filme_it)
                }

                else {
                    imgFilmeIcon.setImageResource(R.drawable.erro_icon)
                }

            }
        }
    }
}

