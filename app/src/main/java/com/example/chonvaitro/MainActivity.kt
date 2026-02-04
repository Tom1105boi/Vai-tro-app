package com.example.chonvaitro

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var btnSinhVien: LinearLayout
    lateinit var btnGiangVien: LinearLayout
    lateinit var btnPhuHuynh: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnSinhVien = findViewById(R.id.btnSinhVien)
        btnGiangVien = findViewById(R.id.btnGiangVien)
        btnPhuHuynh = findViewById(R.id.btnPhuHuynh)

        btnSinhVien.setOnClickListener {
            Toast.makeText(this, "Chọn Sinh viên", Toast.LENGTH_SHORT).show()
        }

        btnGiangVien.setOnClickListener {
            Toast.makeText(this, "Chọn Giảng viên", Toast.LENGTH_SHORT).show()
        }

        btnPhuHuynh.setOnClickListener {
            Toast.makeText(this, "Chọn Phụ huynh", Toast.LENGTH_SHORT).show()
        }

    }
}
