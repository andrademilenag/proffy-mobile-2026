package com.rafael.proffy.ui.finallyComponent

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.rafael.proffy.R
import com.rafael.proffy.databinding.ActivityFinallyBinding
import com.rafael.proffy.ui.login.LoginActivity

class FinallyActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFinallyBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFinallyBinding.inflate(layoutInflater)
        val view = binding.root

        enableEdgeToEdge()
        setContentView(view)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val buttonGoToLogin = binding.buttonGoToLogin
        val textViewTitle = binding.textViewTitleFinally
        val textViewSubtitle = binding.textViewSubtitle

        val title = intent.getStringExtra("textViewTitleFinally")
        val subtitle = intent.getStringExtra("textViewSubtitleFinally")
        val titleButton = intent.getStringExtra("titleButton")

        // Só troca o texto se ele foi enviado; assim a tela de recuperação de senha mantém os textos do layout
        title?.let { textViewTitle.text = it }
        subtitle?.let { textViewSubtitle.text = it }
        titleButton?.let { buttonGoToLogin.text = it }

        buttonGoToLogin.setOnClickListener {
            goToLogin()
        }
    }

    private fun goToLogin() {
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        startActivity(intent)
        finish()
    }
}