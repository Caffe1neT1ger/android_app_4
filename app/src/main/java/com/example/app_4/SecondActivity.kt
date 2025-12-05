package com.example.app_4

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.app_4.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Получение входящих intent из MainActivity
        val incoming = intent?.getStringExtra("text") ?: "Нет текста"
        binding.textFromMain.text = incoming
        // Получение входящих intent из MainActivity
        val incoming_dynamic_text = intent?.getStringExtra("dynamic_text") ?: "Нет текста"
        binding.dynamicText2.setText(incoming_dynamic_text)

        // Слушатель событий на кнопку при нажатии
        binding.btnCh2.setOnClickListener {
            // Получение объектов из UI
            val answer = binding.plainText2.text.toString()
            val dynamicText = findViewById<EditText>(R.id.dynamicText2)

            // Создания экземпляра Intent, с помощью которого передаются данные с MainActivity
            val resultIntent = Intent(this, MainActivity::class.java).apply {
                putExtra("back_text", answer)
                putExtra("dynamic_text", dynamicText.text.toString())
            }
            // Отрисовка Activity
            startActivity(resultIntent)
        }
    }


}
