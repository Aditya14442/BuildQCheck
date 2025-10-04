package com.example.bqc

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.bqc.databinding.ActivityAddSiteBinding
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

class AddSite : AppCompatActivity() {
    private lateinit var binding: ActivityAddSiteBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAddSiteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val documentId = intent.getStringExtra("documentID")
        val name = binding.etSiteName
        val description = binding.etDescription
        val materialsUsed = binding.etMaterialsUsed
        val siteType = binding.toggleSiteType
        val currentWork = binding.etWorkInProgress
        val totalBudget = binding.etTotalBudget
        val spendings = binding.etSpent
        val startDate = binding.etStartDate
        val endDate = binding.etEndDate
        val siteStatus = binding.toggleSiteStatus
        val submitBtn = binding.btnAddSite
        val headerText = binding.headerText
        val db = Firebase.firestore
        submitBtn.setOnClickListener {
            Log.v("Debug","Button Clicked")
            val siteData = hashMapOf(
                "name" to name.text.toString(),
                "description" to description.text.toString(),
                "materialsUsed" to materialsUsed.text.toString(),
                "siteType" to when(siteType.checkedButtonId){
                    R.id.btnResidential->"Residential"
                    R.id.btnCommercial->"Commercial"
                    R.id.btnIndustrial->"Industrial"
                    else->"Undefined"
                },
                "currentWork" to currentWork.text.toString(),
                "totalBudget" to totalBudget.text.toString(),
                "spendings" to spendings.text.toString(),
                "startDate" to startDate.text.toString(),
                "endDate" to endDate.text.toString(),
                "siteStatus" to when(siteStatus.checkedButtonId){
                    R.id.btntoStart->"To start"
                    R.id.btnActive->"Active"
                    R.id.btnCompleted->"Completed"
                    else->"Undefined"
                },
                "qualityCheck" to "No data"
            )
            Log.v("Debug","Data is made going to add data")
            db.collection("sites").add(siteData).addOnCompleteListener {
                Toast.makeText(this, "Site added successfully",Toast.LENGTH_SHORT).show()
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish()
            }.addOnFailureListener {
                Toast.makeText(this,"Failed to add document",Toast.LENGTH_SHORT).show()
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish()
            }
        }

        if (documentId!=null){
            submitBtn.text = "Update Info"
            db.collection("sites").document(documentId?:"").get().addOnSuccessListener {
                document->
                    if(document.exists()){
                        name.setText(document.getString("name"))
                        description.setText(document.getString("description"))
                        materialsUsed.setText(document.getString("materialsUsed"))
                        currentWork.setText(document.getString("currentWork"))
                        totalBudget.setText(document.getString("totalBudget"))
                        spendings.setText(document.getString("spendings"))
                        startDate.setText(document.getString("startDate"))
                        endDate.setText(document.getString("endDate"))
                        headerText.setText("Update Construction Site")

                        if(document.getString("siteType")=="Residenial"){
                            siteType.check(R.id.btnResidential)
                        }
                        else if(document.getString("siteType")=="Commercial") {
                            siteType.check(R.id.btnCommercial)
                            }
                        else if(document.getString("siteType")=="Industrial"){
                            siteType.check(R.id.btnIndustrial)
                        }
                        if(document.getString("siteStatus")=="To start"){
                            siteStatus.check(R.id.btntoStart)
                        }
                        else if(document.getString("siteStatus")=="Active") {
                            siteStatus.check(R.id.btnActive)
                        }
                        else if(document.getString("siteStatus")=="Completed"){
                            siteType.check(R.id.btnCompleted)
                        }

            }
            }
            submitBtn.setOnClickListener {
                Log.v("Debug","Button Clicked")
                val siteData = hashMapOf(
                    "name" to name.text.toString(),
                    "description" to description.text.toString(),
                    "materialsUsed" to materialsUsed.text.toString(),
                    "siteType" to when(siteType.checkedButtonId){
                        R.id.btnResidential->"Residential"
                        R.id.btnCommercial->"Commercial"
                        R.id.btnIndustrial->"Industrial"
                        else->"Undefined"
                    },
                    "currentWork" to currentWork.text.toString(),
                    "totalBudget" to totalBudget.text.toString(),
                    "spendings" to spendings.text.toString(),
                    "startDate" to startDate.text.toString(),
                    "endDate" to endDate.text.toString(),
                    "siteStatus" to when(siteStatus.checkedButtonId){
                        R.id.btntoStart->"To start"
                        R.id.btnActive->"Active"
                        R.id.btnCompleted->"Completed"
                        else->"Undefined"
                    }
                )
                db.collection("sites").document(documentId).update(siteData as Map<String,Any>).addOnCompleteListener {
                    Toast.makeText(this, "Site added successfully",Toast.LENGTH_SHORT).show()
                    val intent = Intent(this, MainActivity::class.java)
                    startActivity(intent)
                    finish()
                }.addOnFailureListener {
                    Toast.makeText(this,"Failed to add document",Toast.LENGTH_SHORT).show()
                    val intent = Intent(this, MainActivity::class.java)
                    startActivity(intent)
                    finish()
                }
            }
        }
    }
}