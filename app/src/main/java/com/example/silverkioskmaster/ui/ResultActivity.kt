package com.example.silverkioskmaster.ui

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.silverkioskmaster.R
import com.example.silverkioskmaster.data.DataManager

class ResultActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_SUCCESS = "extra_success"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val resultTextView = findViewById<TextView>(R.id.resultTextView)
        val backToMainButton = findViewById<Button>(R.id.backToMainButton)

        val isSuccess = intent.getBooleanExtra(EXTRA_SUCCESS, false)

        if (isSuccess) {
            resultTextView.text = "성공!"
            // 성공했을 때만 레벨업 및 경험치 획득
            updateUserProgress()
        } else {
            resultTextView.text = "괜찮아요,\n다시 해볼까요?"
        }

        backToMainButton.setOnClickListener {
            finish()
        }
    }

    private fun updateUserProgress() {
        val userProgress = DataManager.loadUserProgress()
        val updatedProgress = userProgress.copy(
            currentLevel = userProgress.currentLevel + 1,
            experience = userProgress.experience + 10 // 경험치 10점 획득
        )
        DataManager.saveUserProgress(updatedProgress)
    }
}
