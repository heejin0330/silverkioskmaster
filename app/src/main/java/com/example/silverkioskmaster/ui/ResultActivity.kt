package com.example.silverkioskmaster.ui

import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.Group
import com.example.silverkioskmaster.R
import com.example.silverkioskmaster.data.DataManager

class ResultActivity : AppCompatActivity(), QuizDialogFragment.QuizResultListener {

    companion object {
        const val EXTRA_SUCCESS = "extra_success"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val resultTextView = findViewById<TextView>(R.id.resultTextView)
        val actionButton = findViewById<Button>(R.id.actionButton)
        val infographicGroup = findViewById<Group>(R.id.infographicGroup)
        val levelChangeTextView = findViewById<TextView>(R.id.levelChangeTextView)
        val expProgressBar = findViewById<ProgressBar>(R.id.expProgressBar)

        val isSuccess = intent.getBooleanExtra(EXTRA_SUCCESS, false)
        val currentLevel = intent.getIntExtra("EXTRA_LEVEL", 1)

        if (isSuccess) {
            resultTextView.text = "성공!"
            actionButton.text = "다음 레벨"
            actionButton.isEnabled = false // 애니메이션 전까지 비활성화

            val oldProgress = DataManager.loadUserProgress()
            val newLevel = updateUserProgress()

            // 1.5초 후에 인포그래픽 애니메이션 시작
            Handler(Looper.getMainLooper()).postDelayed({
                resultTextView.visibility = View.GONE
                infographicGroup.visibility = View.VISIBLE

                levelChangeTextView.text = "레벨 ${oldProgress.currentLevel} → 레벨 $newLevel"
                
                // ProgressBar 애니메이션
                val newExp = DataManager.loadUserProgress().experience
                val progressAnimator = ObjectAnimator.ofInt(expProgressBar, "progress", 0, newExp % 100) // 경험치는 100마다 초기화된다고 가정
                progressAnimator.duration = 1000
                progressAnimator.start()

                // 애니메이션이 끝난 후 버튼 활성화
                Handler(Looper.getMainLooper()).postDelayed({
                    actionButton.isEnabled = true
                    if (newLevel % 5 == 0) {
                        showQuizPopup()
                    }
                }, 1200)

            }, 1500)
            
            actionButton.setOnClickListener {
                val intent = Intent(this, CafeActivity::class.java).apply {
                    putExtra("EXTRA_LEVEL", newLevel)
                }
                startActivity(intent)
                finish()
            }

        } else {
            resultTextView.text = "괜찮아요,\n다시 해볼까요?"
            actionButton.text = "다시 도전"
            actionButton.setOnClickListener {
                val intent = Intent(this, CafeActivity::class.java).apply {
                    putExtra("EXTRA_LEVEL", currentLevel)
                }
                startActivity(intent)
                finish()
            }
        }
    }

    private fun updateUserProgress(): Int {
        val userProgress = DataManager.loadUserProgress()
        val updatedProgress = userProgress.copy(
            currentLevel = userProgress.currentLevel + 1,
            experience = userProgress.experience + 10
        )
        DataManager.saveUserProgress(updatedProgress)
        return updatedProgress.currentLevel
    }

    private fun showQuizPopup() {
        val quizDialogFragment = QuizDialogFragment()
        quizDialogFragment.show(supportFragmentManager, "QuizDialogFragment")
    }

    override fun onQuizResult(isCorrect: Boolean) {
        if (isCorrect) {
            Toast.makeText(this, "정답입니다! 칭찬 스탬프 +1", Toast.LENGTH_SHORT).show()
            val userProgress = DataManager.loadUserProgress()
            val updatedProgress = userProgress.copy(
                stamps = userProgress.stamps + 1
            )
            DataManager.saveUserProgress(updatedProgress)
        } else {
            Toast.makeText(this, "아쉽지만 괜찮아요!", Toast.LENGTH_SHORT).show()
        }
    }
}
