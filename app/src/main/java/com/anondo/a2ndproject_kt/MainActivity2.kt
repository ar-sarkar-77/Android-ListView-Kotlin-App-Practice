package com.anondo.a2ndproject_kt

import android.content.SharedPreferences
import android.content.SharedPreferences.Editor
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.w3c.dom.Text

class MainActivity2 : AppCompatActivity() {

    private lateinit var name : TextView
    private lateinit var number : TextView
    private lateinit var sharedPreferences: SharedPreferences
    lateinit var editor: Editor


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)
        name=findViewById(R.id.name)
        number=findViewById(R.id.number)

        sharedPreferences = getSharedPreferences(""+R.string.app_name , MODE_PRIVATE)
        editor = sharedPreferences.edit()

        var names : String = sharedPreferences.getString("name" , "default name").toString()
        var numbers : String = sharedPreferences.getString("number" , "default number").toString()

        name.text=names
        number.text=numbers


    }
}