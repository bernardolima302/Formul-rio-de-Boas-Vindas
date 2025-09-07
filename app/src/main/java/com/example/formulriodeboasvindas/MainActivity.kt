package com.example.formulriodeboasvindas

import android.os.Bundle
import android.view.View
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

        // --- INÍCIO DO CÓDIGO DA ATIVIDADE ---

        // 1. Referenciar (encontrar) todos os componentes (Views) do layout XML
        val nameEditText: EditText = findViewById(R.id.editTextNome)
        val confirmButton: Button = findViewById(R.id.buttonConfirmar)
        val welcomeTextView: TextView = findViewById(R.id.textViewBoasVindas)
        val avatarImageView: ImageView = findViewById(R.id.imageViewAvatar)

        // 2. Definir um "ouvinte de cliques" para o botão.
        // O código dentro deste bloco só será executado quando o botão for clicado.
        confirmButton.setOnClickListener {
            // 3. Capturar o texto do EditText no momento do clique
            val userName = nameEditText.text.toString()

            // 4. Verificar se o usuário digitou algo (boa prática)
            if (userName.isNotBlank()) {
                // 5. Montar a mensagem e exibi-la no TextView de boas-vindas
                welcomeTextView.text = "Olá, $userName!"

                // 6. Tornar o TextView e a Imagem visíveis
                welcomeTextView.visibility = View.VISIBLE
                avatarImageView.visibility = View.VISIBLE
            }
        }
    }
}