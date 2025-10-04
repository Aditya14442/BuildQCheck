package com.example.bqc

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.bqc.databinding.ActivityAboutScreenBinding

class AboutScreen : AppCompatActivity() {
    private lateinit var binding: ActivityAboutScreenBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAboutScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = ""
        val versionName = packageManager.getPackageInfo(packageName, 0).versionName
        binding.txtVersion.text = "Version $versionName"
    }

    fun openPrivacyPolicy(view: View) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.constructiontech.com/privacy"))
        startActivity(intent)
    }

    fun openTermsOfService(view: View) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.constructiontech.com/terms"))
        startActivity(intent)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}