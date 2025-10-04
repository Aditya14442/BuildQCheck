package com.example.bqc

import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.PopupWindow
import androidx.fragment.app.Fragment

class materialinfofragment: Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.materialinfo,container,false)
        val concrete = view.findViewById<Button>(R.id.btnConcrete)
        val steel = view.findViewById<Button>(R.id.btnSteelBars)
        val brick = view.findViewById<Button>(R.id.btnBricks)
        val wiring = view.findViewById<Button>(R.id.btnWiring)
        val waterproofing = view.findViewById<Button>(R.id.btnWaterproofing)
        val plaster = view.findViewById<Button>(R.id.btnPlaster)
        val fireSafety = view.findViewById<Button>(R.id.btnFireSafety)
        val inflater = layoutInflater
        concrete.setOnClickListener{
            val popupView = inflater.inflate(R.layout.concrete, null)
            val popupWindow = PopupWindow(
                popupView,
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                true
            )
            popupWindow.showAtLocation(it, Gravity.CENTER, 0, 0)
        }
        steel.setOnClickListener{
            val popupView = inflater.inflate(R.layout.steel, null)
            val popupWindow = PopupWindow(
                popupView,
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                true
            )
            popupWindow.showAtLocation(it, Gravity.CENTER, 0, 0)
        }
        brick.setOnClickListener{
            val popupView = inflater.inflate(R.layout.bricks, null)
            val popupWindow = PopupWindow(
                popupView,
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                true
            )
            popupWindow.showAtLocation(it, Gravity.CENTER, 0, 0)
        }
        wiring.setOnClickListener{
            val popupView = inflater.inflate(R.layout.wiring, null)
            val popupWindow = PopupWindow(
                popupView,
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                true
            )
            popupWindow.showAtLocation(it, Gravity.CENTER, 0, 0)
        }
        waterproofing.setOnClickListener{
            val popupView = inflater.inflate(R.layout.waterproofing, null)
            val popupWindow = PopupWindow(
                popupView,
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                true
            )
            popupWindow.showAtLocation(it, Gravity.CENTER, 0, 0)
        }
        plaster.setOnClickListener{
            val popupView = inflater.inflate(R.layout.plaster, null)
            val popupWindow = PopupWindow(
                popupView,
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                true
            )
            popupWindow.showAtLocation(it, Gravity.CENTER, 0, 0)
        }
        fireSafety.setOnClickListener{
            val popupView = inflater.inflate(R.layout.firesafety, null)
            val popupWindow = PopupWindow(
                popupView,
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                true
            )
            popupWindow.showAtLocation(it, Gravity.CENTER, 0, 0)
        }
        return view
    }
}