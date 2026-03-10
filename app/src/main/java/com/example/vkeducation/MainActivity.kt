package com.example.vkeducation

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.net.toUri

class MainActivity : AppCompatActivity() {

    private lateinit var editTextInput: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        editTextInput = findViewById(R.id.editTextMainActivity)

        // Явный интент - открыть вторую Activity
        findViewById<Button>(R.id.openActivityButton)?.setOnClickListener {
            openSecondActivity()
        }

        // Неявный интент - позвонить
        findViewById<Button>(R.id.callToFriendButton)?.setOnClickListener {
            callToFriend()
        }

        // Системный интент - поделиться
        findViewById<Button>(R.id.shareText)?.setOnClickListener {
            shareText()
        }
    }

    private fun openSecondActivity(){
        val text = editTextInput.text.toString().trim()
        if (text.isEmpty()){
            Toast.makeText(this, "Введите текст!", Toast.LENGTH_SHORT).show()
            return
        }
        val intent = Intent(this, SecondActivity::class.java).apply {
            putExtra("userText", text)
        }
        startActivity(intent)
    }

    private fun callToFriend(){
        val phoneNumber = editTextInput.text.toString().trim()
        if (!isValidPhone(phoneNumber)){
            Toast.makeText(this, "Введите корректный номер телефона (+7 или 8)", Toast.LENGTH_SHORT).show()
            return
        }
        val intent = Intent(Intent.ACTION_DIAL).apply {
            data = "telephone:$phoneNumber".toUri()
        }
        startActivity(intent)
    }

    private fun shareText(){
        val text = editTextInput.text.toString().trim()
        if (text.isEmpty()) {
            Toast.makeText(this, "Введите текст для отправки!", Toast.LENGTH_SHORT).show()
            return
        }
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
        }
        startActivity(Intent.createChooser(intent, "Поделиться через..."))
    }




    private fun isValidPhone(phone: String): Boolean {
        val regex = Regex("^[8+7]?[0-9]{10,11}$")
        return regex.matches(phone)
    }
}