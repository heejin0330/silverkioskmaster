package com.example.silverkioskmaster.ui

import android.content.Intent
import android.os.Bundle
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

        // Intent로부터 레벨 정보 받기
        val level = intent.getIntExtra("EXTRA_LEVEL", 1)
        currentMission = MissionManager.getMissionForLevel(level)

        // UI 요소 초기화
        val missionTextView = findViewById<TextView>(R.id.missionTextView)
        val hotButton = findViewById<Button>(R.id.hotButton)
        val iceButton = findViewById<Button>(R.id.iceButton)
        val addToCartButton = findViewById<Button>(R.id.addToCartButton)
        val backButton = findViewById<TextView>(R.id.backButton)

        // 미션 정보가 없으면 액티비티 종료
        if (currentMission == null) {
            Toast.makeText(this, "미션을 불러오지 못했습니다.", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        // 미션 텍스트 설정
        missionTextView.text = currentMission!!.description

        // 옵션 버튼 리스너
        hotButton.setOnClickListener {
            selectedOption = "hot"
            Toast.makeText(this, "따뜻하게 선택", Toast.LENGTH_SHORT).show()
            // TODO: 선택된 버튼에 시각적 피드백 추가 (예: 배경색 변경)
        }

        iceButton.setOnClickListener {
            selectedOption = "ice"
            Toast.makeText(this, "시원하게 선택", Toast.LENGTH_SHORT).show()
            // TODO: 선택된 버튼에 시각적 피드백 추가
        }

        // 담기 버튼 리스너 (정답 확인)
        addToCartButton.setOnClickListener {
            if (selectedOption == null) {
                Toast.makeText(this, "옵션을 선택해 주세요.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val isSuccess = selectedOption == currentMission!!.requiredOption
            
            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra(ResultActivity.EXTRA_SUCCESS, isSuccess)
            startActivity(intent)
            finish()
        }
        
        // 뒤로가기 버튼 리스너
        backButton.setOnClickListener {
            finish()
        }
    }
}
