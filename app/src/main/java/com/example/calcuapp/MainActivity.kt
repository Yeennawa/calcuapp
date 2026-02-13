package com.example.calcuapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.GridLayout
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

        // 1. เชื่อมหน้าจอ UI
        val display = findViewById<TextView>(R.id.txtDisplay)
        val grid = findViewById<GridLayout>(R.id.grid)

        // 2. เชื่อมปุ่มเครื่องหมาย (เช็ค ID ใน XML ให้ตรงกันด้วยนะครับ)
        val btnPlus = findViewById<Button>(R.id.btnPlus)
        val btnMinus = findViewById<Button>(R.id.btnMinus)
        val btnTimes = findViewById<Button>(R.id.btnMultiply)
        val btnDivide = findViewById<Button>(R.id.btnDivide)
        val btnEqual = findViewById<Button>(R.id.btnEqual) // แก้จาก R.id.grid เป็น ID ของปุ่มเท่ากับ

        // 3. เรียกใช้งาน Class Logiccal (Java)
        val logic = Logiccal()

        // 4. ตั้งค่าปุ่มตัวเลข (ใช้ Loop เหมือนเดิม)
        for (i in 0 until grid.childCount) {
            val btn = grid.getChildAt(i)
            if (btn is Button && btn.tag != null) {
                btn.setOnClickListener {
                    if (display.text.toString() == "0") {
                        display.text = btn.tag.toString()
                    } else {
                        display.append(btn.tag.toString())
                    }
                }
            }
        }

        // 5. ตั้งค่าปุ่มเครื่องหมาย
        btnPlus.setOnClickListener { display.append("+") }
        btnMinus.setOnClickListener { display.append("-") }
        btnTimes.setOnClickListener { display.append("*") }
        btnDivide.setOnClickListener { display.append("/") }

        // 6. คำนวณผลลัพธ์เมื่อกดปุ่มเท่ากับ
        btnEqual.setOnClickListener {
            val exp = display.text.toString()
            try {
                when {
                    exp.contains("+") -> {
                        val p = exp.split("+")
                        if (p.size == 2) display.text = logic.plus(p[0].trim().toInt(), p[1].trim().toInt()).toString()
                    }
                    exp.contains("-") -> {
                        val p = exp.split("-")
                        if (p.size == 2) display.text = logic.minus(p[0].trim().toInt(), p[1].trim().toInt()).toString()
                    }
                    exp.contains("*") -> {
                        val p = exp.split("*")
                        if (p.size == 2) display.text = logic.times(p[0].trim().toInt(), p[1].trim().toInt()).toString()
                    }
                    exp.contains("/") -> {
                        val p = exp.split("/")
                        if (p.size == 2) display.text = logic.divided(p[0].trim().toInt(), p[1].trim().toInt()).toString()
                    }
                }
            } catch (e: Exception) {
                display.text = "Error"
            }
        }
    }
}
