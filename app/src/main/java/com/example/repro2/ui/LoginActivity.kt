package com.example.repro2.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import com.example.repro2.R
import com.example.repro2.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        setContentView(R.layout.activity_login)
        val aceptarButton : Button = findViewById<Button>(R.id.aceptarLogin)
        aceptarButton.setOnClickListener {
            doLogin()
        }



    }
    fun doLogin() {
        val username: EditText = findViewById<EditText>(R.id.username)
        val password: EditText = findViewById<EditText>(R.id.password)
        if(username.text.isNotEmpty() && password.text.isNotEmpty()){
            if (username.text.toString() == "admin" && password.text.toString() == "123") {

                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Usuario incorrecto", Toast.LENGTH_SHORT).show()
            }
        }else{
            Toast.makeText(this, "Datos obligatorios", Toast.LENGTH_SHORT).show()
        }






    }



}