package com.example.bqc

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.bqc.databinding.ActivityQualityQuizBinding
import com.example.bqc.databinding.ActivityReportIssuesBinding
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

class QualityQuiz : AppCompatActivity() {
    private lateinit var binding: ActivityQualityQuizBinding
    private var goodCount = 0
    private var averageCount = 0
    private var badCount = 0
    private val badMaterials = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quality_quiz)

        val resultTextView: TextView = findViewById(R.id.resultTextView)
        val checkButton: Button = findViewById(R.id.checkQualityButton)
        val db = Firebase.firestore
        val documentID = intent.getStringExtra("documentID")
        checkButton.setOnClickListener {
            // Reset all counters
            goodCount = 0
            averageCount = 0
            badCount = 0
            badMaterials.clear()

            // Run evaluations
            evaluate(
                findViewById(R.id.brickClassGroup),
                mapOf(
                    R.id.brickOptionA to "Bad",
                    R.id.brickOptionB to "Average",
                    R.id.brickOptionC to "Good",
                    R.id.brickOptionD to "Good"
                ),
                "Bricks"
            )

            evaluate(
                findViewById(R.id.steelGradeGroup),
                mapOf(
                    R.id.steelOptionA to "Average",
                    R.id.steelOptionB to "Good",
                    R.id.steelOptionC to "Good",
                    R.id.steelOptionD to "Bad"
                ),
                "TMT Steel"
            )

            evaluate(
                findViewById(R.id.concreteGradeGroup),
                mapOf(
                    R.id.concreteOptionA to "Bad",
                    R.id.concreteOptionB to "Average",
                    R.id.concreteOptionC to "Good",
                    R.id.concreteOptionD to "Good"
                ),
                "Concrete"
            )

            evaluate(
                findViewById(R.id.waterAbsorptionGroup),
                mapOf(
                    R.id.absorpOptionA to "Bad",
                    R.id.absorpOptionB to "Average",
                    R.id.absorpOptionC to "Good",
                    R.id.absorpOptionD to "Good"
                ),
                "Brick Water Absorption"
            )

            evaluate(
                findViewById(R.id.waterproofingGroup),
                mapOf(
                    R.id.waterproofOptionA to "Bad",
                    R.id.waterproofOptionB to "Average",
                    R.id.waterproofOptionC to "Good",
                    R.id.waterproofOptionD to "Good"
                ),
                "Waterproofing"
            )

            evaluate(
                findViewById(R.id.wiringGroup),
                mapOf(
                    R.id.wiringOptionA to "Bad",
                    R.id.wiringOptionB to "Average",
                    R.id.wiringOptionC to "Good",
                    R.id.wiringOptionD to "Good"
                ),
                "Electrical Wiring"
            )

            evaluate(
                findViewById(R.id.fireRatingGroup),
                mapOf(
                    R.id.fireOptionA to "Bad",
                    R.id.fireOptionB to "Average",
                    R.id.fireOptionC to "Average",
                    R.id.fireOptionD to "Good"
                ),
                "Fire Door Rating"
            )

            evaluate(
                findViewById(R.id.plasterThicknessGroup),
                mapOf(
                    R.id.plasterOptionA to "Bad",
                    R.id.plasterOptionB to "Average",
                    R.id.plasterOptionC to "Good",
                    R.id.plasterOptionD to "Good"
                ),
                "Plaster Thickness"
            )

            val result = buildResultReport()
            resultTextView.text = result
            Log.v("debugApp","Changed result, now updating data")
            if(documentID!=null){
            db.collection("sites").document(documentID?:"").update("qualityCheck",result).addOnCompleteListener {
                Toast.makeText(this,"Updated quality check in the database",Toast.LENGTH_SHORT).show()
            }.addOnFailureListener {
                Toast.makeText(this,"Failed to update quality check in the database",Toast.LENGTH_SHORT).show()
            }
            }
            else{
                Toast.makeText(this,"Invalid documentID",Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun evaluate(group: RadioGroup, answerKey: Map<Int, String>, materialName: String) {
        val selectedId = group.checkedRadioButtonId
        when (answerKey[selectedId]) {
            "Good" -> goodCount++
            "Average" -> averageCount++
            "Bad" -> {
                badCount++
                badMaterials.add(materialName)
            }
        }
    }

    private fun buildResultReport(): String {
        val total = goodCount + averageCount + badCount

        val summary = when {
            goodCount >= 6 -> "✅ Most materials are GOOD. Construction quality looks solid!"
            averageCount >= 4 -> "⚠️ Several materials are AVERAGE. May need a few improvements."
            badCount >= 2 -> "❌ Warning: Multiple BAD materials detected. Please take action!"
            else -> "✅ Mostly acceptable, with a few areas to monitor."
        }

        val badList = if (badMaterials.isNotEmpty()) {
            "\n\n🛑 Bad Materials Used:\n• " + badMaterials.joinToString("\n• ")
        } else {
            "\n\n🎉 No bad materials detected!"
        }

        return """
            🧾 Quality Check Report:
            • Good: $goodCount
            • Average: $averageCount
            • Bad: $badCount
            • Total Checks: $total
            
            📊 Verdict:
            $summary
            
            $badList
        """.trimIndent()
    }
}