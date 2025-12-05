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
import com.example.app_4.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    // Объект, поволяющий раюотать с обхектами UI
    private lateinit var binding: ActivityMainBinding

    private val secondLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->

        if (result.resultCode == RESULT_OK) {

            val data = result.data

            val returned = data?.getStringExtra("RESULT_TEXT") ?: ""
            val dynamic = data?.getStringExtra("DYNAMIC_TEXT") ?: ""
       
            binding.btnCh1.text = returned
            binding.dynamicText.setText(dynamic)
        }


    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        //  Проверка налчия "входящего" intent для последущего вывода текста на экран
        intent?.getStringExtra("back_text")?.let {
            findViewById<TextView>(R.id.textFromAct2).text = it
        }
        intent?.getStringExtra("dynamic_text")?.let {
            findViewById<TextView>(R.id.dynamicText).setText(it)
        }
        // Получение объекта кнопки и навешивание слушателя событий на нее
        val button = findViewById<Button>(R.id.btnCh1)
        button.setOnClickListener { changeAct(it) }
    }

    // Обработка нажатия на кнопку
    fun changeAct(view: View) {
        // Получения объектов UI для вазимодейсвтия с ними
        val editText = findViewById<EditText>(R.id.plainText1)
        val dynamicText = findViewById<EditText>(R.id.dynamicText)
        // Создания экземпляра Intent, с помощью которого передаются данные со вторым Activity
        val intent = Intent(this, SecondActivity::class.java)
        // Добвление данных в intent
        intent.putExtra("dynamic_text", dynamicText.text.toString())
        intent.putExtra("text", editText.text.toString())
        // Запуск второго activity
        secondLauncher.launch(intent)
    }
}
