package com.example.bqc

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.bqc.databinding.ActivityReportIssuesBinding
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.firestore

class ReportIssues : AppCompatActivity() {
    private lateinit var binding: ActivityReportIssuesBinding
    private lateinit var firebaseAuth : FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding=ActivityReportIssuesBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val db = Firebase.firestore
        val firebaseAuth = FirebaseAuth.getInstance()
        val documentId = intent.getStringExtra("documentID")
        val categoryDropdown = binding.dropdownCategory
        val descriptionInput = binding.inputDescription


        val categories = arrayOf("App Crash", "Bug Report", "Payment Issue", "Other")
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, categories)
        categoryDropdown.setAdapter(adapter)
        binding.btnSubmit.setOnClickListener {
            val category = categoryDropdown.text.toString().trim()
            val description = descriptionInput.text.toString().trim()
            if (category.isEmpty() || description.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            } else {
                db.collection("sites").document(documentId?:"").update("report","${firebaseAuth.currentUser?.email}'s report ${category} : ${description}").addOnCompleteListener {
                    Toast.makeText(this, "Issue reported successfully!", Toast.LENGTH_LONG).show()
                    finish()
                }.addOnFailureListener {
                    Toast.makeText(this,"Failed to submit report",Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        }
    }
}