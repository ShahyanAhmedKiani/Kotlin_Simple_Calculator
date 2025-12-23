package com.example.kotlin_simplecalculator

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity(), View.OnClickListener {
    lateinit var edta: EditText
    lateinit var edtb: EditText
    lateinit var resulttv: TextView
    lateinit var btnadd: Button
    lateinit var btnsub: Button
    lateinit var btnmul: Button
    lateinit var btndiv: Button





    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        edta = findViewById(R.id.eda)
        edtb = findViewById(R.id.edb)
        resulttv = findViewById(R.id.result)
        btnadd = findViewById(R.id.add)
        btnsub = findViewById(R.id.sub)
        btnmul = findViewById(R.id.mul)
        btndiv = findViewById(R.id.div)
        btnadd.setOnClickListener(this)
        btnsub.setOnClickListener(this)
        btnmul.setOnClickListener(this)
        btndiv.setOnClickListener(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onClick(v: View?) {
        var result=0.0
        val a=edta.text.toString().toDouble()
        val b=edtb.text.toString().toDouble()
        when (v?.id) {
            R.id.add -> {
                result = a + b
            }
            R.id.sub -> {
                result = a - b
            }
            R.id.mul -> {
                result = a * b
            }
            R.id.div -> {
                result = a / b
            }
        }
        resulttv.text="Result is $result"




    }
}