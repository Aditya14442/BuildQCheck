package com.example.bqc

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.bqc.databinding.ActivitySiteActionsBinding

class SiteActions : AppCompatActivity() {
    private lateinit var binding: ActivitySiteActionsBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySiteActionsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val documentID = intent.getStringExtra("documentID")
        binding.qualityCheck.setOnClickListener {
            val i =Intent(this,MainActivity::class.java)
            i.putExtra("documentID",documentID)
        }
        binding.qualityCheck.setOnClickListener {
            val i = Intent(this,QualityQuiz::class.java)
            i.putExtra("documentID",documentID)
            startActivity(i)
        }
        binding.report.setOnClickListener {
            val i =Intent(this,ReportIssues::class.java)
            i.putExtra("documentID",documentID)
            startActivity(i)
        }
    }
}