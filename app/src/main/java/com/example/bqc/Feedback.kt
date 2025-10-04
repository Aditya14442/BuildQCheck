package com.example.bqc

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.bqc.databinding.ActivityFeedbackBinding
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

class Feedback : AppCompatActivity() {
    private lateinit var binding: ActivityFeedbackBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityFeedbackBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val db = Firebase.firestore
        binding.btnSubmitFeedback.setOnClickListener {
            val data = hashMapOf(
                "feedback" to binding.editFeedback.text.toString(),
                "rating" to binding.feedbackRating.rating.toInt()
            )
            db.collection("feedback").add(data).addOnCompleteListener {
                Toast.makeText(this,"Feedback Sent.",Toast.LENGTH_SHORT).show()
                finish()
            }.addOnFailureListener {
                Toast.makeText(this,"Failed to send feedback.",Toast.LENGTH_SHORT).show()
                finish()
            }
        }

    }
}