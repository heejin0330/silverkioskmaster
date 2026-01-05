package com.example.silverkioskmaster

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.silverkioskmaster.data.DataManager
import com.example.silverkioskmaster.data.UserProgress
import java.util.*

/**
 * 앱의 메인 화면을 제어하는 액티비티입니다.
 * 레벨 관리, UI 업데이트, 퀴즈 로직, 알림 설정 등 핵심 기능을 담당합니다.
 */
class MainActivity : AppCompatActivity() {

    // UI 요소 변수 선언
    private lateinit var levelTextView: TextView
    private lateinit var expTextView: TextView
    private lateinit var gameStartButton: Button
    private lateinit var currentLevelChallengeText: TextView

    // 사용자 진행 상태 데이터
    private lateinit var userProgress: UserProgress

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // XML 레이아웃의 뷰들을 코드와 연결합니다.
        levelTextView = findViewById(R.id.levelTextView)
        expTextView = findViewById(R.id.expTextView)
        gameStartButton = findViewById(R.id.gameStartButton)
        currentLevelChallengeText = findViewById(R.id.currentLevelChallengeText)

        // '게임 시작' 버튼 클릭 시 동작 설정
        gameStartButton.setOnClickListener {
            // 현재 레벨에 맞는 게임 액티비티를 시작합니다.
            // 지금은 카페 시나리오만 실행합니다.
            val intent = Intent(this, com.example.silverkioskmaster.ui.CafeActivity::class.java).apply {
                putExtra("EXTRA_LEVEL", userProgress.currentLevel)
            }
            startActivity(intent)
        }
        
        // 매일 특정 시간에 알림을 설정합니다.
        setupDailyNotification()
    }

    override fun onResume() {
        super.onResume()
        // 화면이 다시 보일 때마다 데이터를 로드하고 UI를 업데이트합니다.
        loadData()
        updateUI()
    }

    /**
     * 현재 레벨과 경험치를 UI에 표시합니다.
     */
    private fun updateUI() {
        levelTextView.text = "레벨: ${userProgress.currentLevel}"
        expTextView.text = "경험치: ${userProgress.experience}"
        currentLevelChallengeText.text = "(현재 Level ${userProgress.currentLevel} 도전!)"
    }

    /**
     * DataManager를 사용하여 데이터를 불러옵니다.
     */
    private fun loadData() {
        userProgress = DataManager.loadUserProgress()
    }

    /**
     * 건강 상식 퀴즈 팝업창을 띄웁니다.
     */
    private fun showQuizPopup() {
        val quiz = QuizManager.getRandomQuiz() // 퀴즈 매니저에서 퀴즈 가져오기

        AlertDialog.Builder(this)
            .setTitle("✨건강 상식 퀴즈✨")
            .setMessage(quiz.question)
            .setPositiveButton("O") { dialog, _ ->
                // TODO: 정답 처리 및 보상 로직
                Log.d("Quiz", "선택: O, 정답: ${quiz.answer}")
                dialog.dismiss()
            }
            .setNegativeButton("X") { dialog, _ ->
                Log.d("Quiz", "선택: X, 정답: ${quiz.answer}")
                dialog.dismiss()
            }
            .setCancelable(false) // 팝업 바깥을 눌러도 닫히지 않게 설정
            .show()
    }
    
    /**
     * 매일 특정 시간(예: 오전 9시)에 알림을 설정하는 기초 코드입니다.
     */
    private fun setupDailyNotification() {
        val alarmManager = getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(this, NotificationReceiver::class.java) // 알림을 수신할 BroadcastReceiver
        
        val pendingIntent = PendingIntent.getBroadcast(
            this, 
            0, 
            intent, 
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val calendar = Calendar.getInstance().apply {
            timeInMillis = System.currentTimeMillis()
            set(Calendar.HOUR_OF_DAY, 9) // 오전 9시로 설정
            set(Calendar.MINUTE, 0)
        }

        // 매일 반복되도록 설정
        alarmManager.setInexactRepeating(
            AlarmManager.RTC_WAKEUP,
            calendar.timeInMillis,
            AlarmManager.INTERVAL_DAY, // 하루 간격
            pendingIntent
        )
    }
}

/**
 * 알림을 수신하는 BroadcastReceiver 클래스입니다.
 * AndroidManifest.xml에 등록이 필요합니다.
 */
class NotificationReceiver : android.content.BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        // 여기에 알림을 생성하고 표시하는 코드를 작성합니다.
        Log.d("Notification", "매일 알림을 받을 시간입니다.")
        // 예: NotificationManager를 사용하여 푸시 알림 생성
    }
}
