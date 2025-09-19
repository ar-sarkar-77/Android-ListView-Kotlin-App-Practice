package com.anondo.a2ndproject_kt

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.content.SharedPreferences.Editor
import android.media.MediaPlayer
import android.net.ConnectivityManager
import android.net.NetworkInfo
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.Animation
import android.widget.BaseAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast

import androidx.appcompat.app.AppCompatActivity
import androidx.transition.Visibility
import com.airbnb.lottie.Lottie
import com.airbnb.lottie.LottieAnimationView
import java.util.stream.IntStream

class MainActivity : AppCompatActivity() {

    lateinit var listView : ListView

    val userMap = linkedMapOf<String , String>()
    val userList = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        listView =  findViewById(R.id.listView)


        userMap["name"] = "AR Developer"
        userMap["role"] = "Android Developer"
        userMap["language"] = "Kotlin"
        userMap["mission"] = "Master AI"


        for((key , value) in userMap){
            userList.add( "$key : $value")
        }


        listView.adapter = MyAdapter(this , userList)


    }

    class MyAdapter(val context: Context , val dataList: ArrayList<String>) : BaseAdapter() {
        override fun getCount(): Int {

            return dataList.size
        }

        override fun getItem(position: Int): Any {

            return dataList[position]
        }

        override fun getItemId(position: Int): Long {

            return position.toLong()
        }

        override fun getView(position: Int, view: View?, parent: ViewGroup?): View {
            val layoutInflater = LayoutInflater.from(context)

            val view =layoutInflater.inflate(R.layout.item , parent , false)

            var edtNum : TextView = view.findViewById(R.id.edtNum)
            var edtNam : TextView = view.findViewById(R.id.edtNam)
            var btn : Button = view.findViewById(R.id.btn)

            edtNam.text = dataList[position]

            return view
        }


    }


}