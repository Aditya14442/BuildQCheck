package com.example.bqc

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.fragment.app.Fragment

class homefragment: Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view =  inflater.inflate(R.layout.homefragment,container,false)
        val addSite = view.findViewById<CardView>(R.id.btnAddSite)
        addSite.setOnClickListener {
            val intent = Intent(requireContext(),AddSite::class.java)
            startActivity(intent)
        }
        val siteList = view.findViewById<CardView>(R.id.btnSiteList)
        siteList.setOnClickListener {
            val intent = Intent(requireContext(),SiteList::class.java)
            startActivity(intent)
        }
        val feedback = view.findViewById<CardView>(R.id.btnSubmitFeedback)
        feedback.setOnClickListener{
            val intent = Intent(requireContext(), Feedback::class.java)
            startActivity(intent)
        }
        val about = view.findViewById<CardView>(R.id.btnAbout)
        about.setOnClickListener{
            val intent = Intent(requireContext(), AboutScreen::class.java)
            startActivity(intent)
        }
        return view
    }
}