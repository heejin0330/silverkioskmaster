package com.example.silverkioskmaster.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.silverkioskmaster.R
import com.example.silverkioskmaster.data.Mission
import com.example.silverkioskmaster.data.MissionManager

class CafeActivity : AppCompatActivity() {

    private var currentMission: Mission? = null
    private var selectedOption: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cafe)

        val level = intent.getIntExtra("EXTRA_LEVEL", 1)
        currentMission = MissionManager.getMissionForLevel(level)

        val missionTextView = findViewById<TextView>(R.id.missionTextView)
        val menuNameTextView = findViewById<TextView>(R.id.menuNameTextView)
        val hotButton = findViewById<Button>(R.id.hotButton)
        val iceButton = findViewById<Button>(R.id.iceButton)
        val orderButton = findViewById<Button>(R.id.addToCartButton)
        val backButton = findViewById<TextView>(R.id.backButton)

        if (currentMission == null) {
            Toast.makeText(this, "모든 레벨을 완료했거나, 미션을 불러오지 못했습니다.", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        missionTextView.text = currentMission!!.description
        menuNameTextView.text = "${currentMission!!.itemName} (4,000원)" // 가격은 임시 하드코딩

        hotButton.setOnClickListener {
            selectedOption = "hot"
            updateSelectionText("따뜻하게")
        }

        iceButton.setOnClickListener {
            selectedOption = "ice"
            updateSelectionText("시원하게")
        }

        orderButton.setOnClickListener {
            if (selectedOption == null) {
                Toast.makeText(this, "옵션을 선택해 주세요.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val isSuccess = selectedOption == currentMission!!.requiredOption
            
            val intent = Intent(this, ResultActivity::class.java).apply {
                putExtra(ResultActivity.EXTRA_SUCCESS, isSuccess)
                putExtra("EXTRA_LEVEL", currentMission!!.level)
            }
            startActivity(intent)
            finish()
        }
        
        backButton.setOnClickListener {
            finish()
        }
    }
    
    private fun updateSelectionText(optionText: String) {
        val selectionTextView = findViewById<TextView>(R.id.selectionTextView)
        val quantity = 1 // 현재는 1개로 고정
        selectionTextView.text = "${currentMission?.itemName} ($optionText) ${quantity}개"
        selectionTextView.visibility = View.VISIBLE
    }
}
