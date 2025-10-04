package com.example.bqc

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.transition.Visibility
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

data class ConstructionSite(
    val name: String,
    val status: String,
    val address: String,
    val documentID: String
)

class SiteAdapter(private val siteList: List<ConstructionSite>) :
    RecyclerView.Adapter<SiteAdapter.SiteViewHolder>() {

    class SiteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val siteName: TextView = itemView.findViewById(R.id.textViewSiteName)
        val siteStatus: TextView = itemView.findViewById(R.id.textViewStatus)
        val siteAddress: TextView =  itemView.findViewById(R.id.textViewAddress)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SiteViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_site_card, parent, false)
        return SiteViewHolder(view)
    }

    override fun onBindViewHolder(holder: SiteViewHolder, position: Int) {
        val site = siteList[position]
        holder.siteName.text = site.name
        holder.siteStatus.text = "Status: ${site.status}"
        holder.siteAddress.text = site.address
        if(site.status.toString()=="Active"){
            holder.siteStatus.background=ContextCompat.getDrawable(holder.itemView.context,R.drawable.status_active_background)
        }
        if(site.status.toString()=="Completed"){
            holder.siteStatus.background=ContextCompat.getDrawable(holder.itemView.context,R.drawable.status_completed_background)
        }
        if(site.status.toString()=="To start"){
            holder.siteStatus.background=ContextCompat.getDrawable(holder.itemView.context,R.drawable.status_ongoing_background)
        }

        holder.itemView.setOnClickListener{
            val context = holder.itemView.context
            val intent = Intent(holder.itemView.context,SiteDetails::class.java)
            intent.putExtra("documentID", site.documentID)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = siteList.size
}


class SiteList : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: SiteAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_site_list)
        val siteList = mutableListOf<ConstructionSite>()
        val db = Firebase.firestore
        setContentView(R.layout.activity_site_list)
        recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = SiteAdapter(siteList)
        recyclerView.adapter = adapter
        val loadingWheel = findViewById<ProgressBar>(R.id.loadingWheel)
        db.collection("sites").get().addOnSuccessListener {
                querySnapshot->
            for (document in querySnapshot){
                val documentId = document.id
                siteList.add(ConstructionSite(document.getString("name")?:"Unknown",document.getString("siteStatus")?:"Unknown",document.getString("description")?:"Unknown",documentId))
            }
            loadingWheel.visibility = View.INVISIBLE
            adapter.notifyDataSetChanged()
        }.addOnFailureListener {
            Toast.makeText(this,"Failed to fetch data", Toast.LENGTH_SHORT).show()
        }


    }
}