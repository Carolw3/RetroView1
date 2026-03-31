package com.jorlina.retroview

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class PrincialActivity : AppCompatActivity() {

    private lateinit var btGet: Button
    private lateinit var btPost: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_princial)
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
        btGet = findViewById(R.id.btGet)
        btPost = findViewById(R.id.btPost)
    }


    private fun initListeners() {

        btGet.setOnClickListener {
            val intent = Intent(this, GetDeleteActivity::class.java)
            startActivity(intent)
        }

        btPost.setOnClickListener {
            val intent = Intent(this, PostPatchActivity::class.java)
            startActivity(intent)
        }

    }

    private fun initUI() {

    }
}