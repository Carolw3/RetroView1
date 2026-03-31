package com.jorlina.retroview.LogInViewMedel

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.jorlina.retroview.PrincialActivity
import com.jorlina.retroview.R
import kotlin.apply
import kotlin.getValue

class MainActivity : AppCompatActivity() {

    private val viewModel: ViewModel by viewModels()
    private lateinit var btLogin: Button

    private lateinit var tvError: TextView
    private lateinit var tvLabelName: TextView
    private lateinit var etName : EditText
    private lateinit var tvLabelPassword: TextView
    private lateinit var etPasswordLogin: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initComponents()
        initListeners()
        initUI()
    }

    private fun initComponents() {
        btLogin = findViewById(R.id.btLogin)
        tvError =  findViewById(R.id.tvError)
        tvLabelName = findViewById(R.id.tvLabelName)
        etName = findViewById(R.id.etName)
        tvLabelPassword = findViewById(R.id.tvLabelPassword)
        etPasswordLogin = findViewById(R.id.etPasswordLogin)
    }

    private fun initListeners() {
        btLogin.setOnClickListener {
            viewModel.login(
                etName.text.toString(),
                etPasswordLogin.text.toString()
            )
        }

        viewModel.errorMessage.observe(this){error ->
            tvError.text = error
        }

        viewModel.loginResult.observe(this){ success ->
            if (success){
                // Guardar userId en SharedPreferences
                val prefs = getSharedPreferences("sync_prefs", MODE_PRIVATE)
                prefs.edit().putString("userId", etName.text.toString()).apply()

                val intent = Intent(this, PrincialActivity::class.java)
                startActivity(intent)
            }
        }

    }



    private fun initUI() {

    }
}