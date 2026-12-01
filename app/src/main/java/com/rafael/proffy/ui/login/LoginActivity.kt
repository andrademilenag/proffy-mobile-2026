package com.rafael.proffy.ui.login

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.rafael.proffy.R
import com.rafael.proffy.databinding.ActivityLoginBinding
import com.rafael.proffy.ui.register.RegisterStepOneActivity
import com.rafael.proffy.ui.forgot.ForgotPasswordActivity
import com.rafael.proffy.ui.home.HomeActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    private val testEmail = "milena@proffy.com"
    private val testPassword = "123456"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityLoginBinding.inflate(layoutInflater)
        val view = binding.root
        enableEdgeToEdge()
        setContentView(view)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val buttonRegister = binding.buttonRegister

        buttonRegister.setOnClickListener {
            handleRegister()
        }

        binding.buttonLogin.setOnClickListener {
            if (validateFields()) {
                if (isLoginCorrect()) {
                    val intent = Intent(this, HomeActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                } else {
                    Toast.makeText(this, "E-mail ou senha incorretos", Toast.LENGTH_SHORT).show()
                }
            }
        }

        val buttonForgot = binding.buttonForgot

        buttonForgot.setOnClickListener {
            val intent = Intent(this, ForgotPasswordActivity::class.java)
            startActivity(intent)
        }
    }

    private fun handleRegister() {
        val intent = Intent(this, RegisterStepOneActivity::class.java)
        startActivity(intent)
    }

    private fun isLoginCorrect(): Boolean {
        val email = binding.textInputEditEmail.text.toString().trim()
        val password = binding.textInputEditPassword.text.toString()

        return email == testEmail && password == testPassword
    }

    private fun validateFields(): Boolean {
        val email = binding.textInputEditEmail.text.toString().trim()
        val password = binding.textInputEditPassword.text.toString()

        var isValid = true

        if (email.isEmpty()) {
            binding.textInputLayoutEmail.error = "Informe o e-mail"
            isValid = false
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.textInputLayoutEmail.error = "E-mail inválido"
            isValid = false
        } else {
            binding.textInputLayoutEmail.error = null
        }

        if (password.isEmpty()) {
            binding.textInputLayoutPassword.error = "Informe a senha"
            isValid = false
        } else {
            binding.textInputLayoutPassword.error = null
        }

        return isValid
    }
}