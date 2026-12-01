package com.rafael.proffy.ui.home

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.rafael.proffy.databinding.ActivityHomeBinding
import android.content.Intent
import android.widget.Toast
import com.rafael.proffy.ui.teacherList.TeacherListActivity
import com.rafael.proffy.ui.login.LoginActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

         val profile = UserProfile(
            name = "Milena Gomes Andrade",
            totalConnections = 285
        )

        binding.textViewUserName.text = profile.name
        binding.textViewTotalConnections.text =
            "Total de ${profile.totalConnections} conexões já realizadas"

        binding.cardStudy.setOnClickListener {
            startActivity(Intent(this, TeacherListActivity::class.java))
        }

        binding.cardTeach.setOnClickListener {
            Toast.makeText(this, "Tela de dar aulas em construção", Toast.LENGTH_SHORT).show()
        }

        binding.buttonLogout.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }
}
