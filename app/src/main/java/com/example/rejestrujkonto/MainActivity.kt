package com.example.rejestrujkonto

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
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
        val button1 = findViewById<Button>(R.id.button1)
        val emailedittext = findViewById<EditText>(R.id.emailedittext)
        val haslo1edittext = findViewById<EditText>(R.id.haslo1edittext)
        val haslo2edittext = findViewById<EditText>(R.id.haslo2edittext)
        val podusmowanietxt = findViewById<TextView>(R.id.podsumowanietextview)

        button1.setOnClickListener {
            val emailstr = emailedittext.text.toString()
            val haslo1str = haslo1edittext.text.toString()
            val haslo2str = haslo2edittext.text.toString()

            if(!emailstr.contains("@")){
                podusmowanietxt.text = "Nieprawidłowy adres e-mail"
            }else{
                if(haslo1str.isNotEmpty()){
                    if (haslo1str == haslo2str){
                        podusmowanietxt.text = "$emailstr"
                    }else{
                        podusmowanietxt.text = "Hasła się różnią"
                    }
                }
            }


        }
    }
}