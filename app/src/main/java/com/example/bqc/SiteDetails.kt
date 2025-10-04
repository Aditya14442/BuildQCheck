package com.example.bqc

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.bqc.databinding.ActivitySiteDetailsBinding
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

class SiteDetails : AppCompatActivity() {
    private lateinit var binding: ActivitySiteDetailsBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySiteDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val db = Firebase.firestore
        val documentID = intent.getStringExtra("documentID")
        if(documentID==null){
            Toast.makeText(this, "null documentID",Toast.LENGTH_SHORT).show()
            finish()
        }
        db.collection("sites").document(documentID?:"").get().addOnSuccessListener {
            document->
            if(document.exists()){
                binding.name.text = document.getString("name")
                binding.description.text=document.getString("description")
                binding.materialsUsed.text="Materials used: "+document.getString("materialsUsed")
                binding.siteTypeText.text="Site Type: "+ document.getString("siteType")
                binding.currentWork.text="Current Work: "+document.getString("currentWork")
                binding.totalBudget.text="Total Budget: "+document.getString("totalBudget")
                binding.spendings.text="Spendings: "+document.getString("spendings")
                binding.startDate.text="Start Date: "+document.getString("startDate")
                binding.endDate.text="End Date: "+document.getString("endDate")
                binding.siteStatusText.text="Site Status: "+document.getString("siteStatus")
                binding.qualityDetails.text = document.getString("qualityCheck")
                if(document.getString("siteStatus")=="Active"){
                    binding.siteStatusText.setTextColor(Color.parseColor("#00FF00"))
                }else if(document.getString("siteStatus")=="Completed"){
                    binding.siteStatusText.setTextColor(Color.parseColor("#0000FF"))
                }else if(document.getString("siteStatus")=="To Start"){
                    binding.siteStatusText.setTextColor(Color.parseColor("#FFFF00"))
                }
            }
        }.addOnFailureListener {
            Toast.makeText(this,"Failed to fetch data",Toast.LENGTH_SHORT).show()
            finish()
        }
        binding.nextBtn.setOnClickListener {
            val i = Intent(this, SiteActions::class.java)
            i.putExtra("documentID",documentID)
            startActivity(i)
        }
        binding.updateBtn.setOnClickListener {
            val i = Intent(this, AddSite::class.java)
            i.putExtra("documentID",documentID)
            startActivity(i)
        }
    }
}