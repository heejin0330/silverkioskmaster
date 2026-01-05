package com.example.silverkioskmaster

/**
 * 퀴즈 데이터를 관리하는 클래스입니다.
 * 이 클래스는 앱에서 사용될 건강 상식 퀴즈를 제공하는 역할을 합니다.
 * 현재는 더미 데이터를 사용하지만, 추후 네트워크나 데이터베이스에서 퀴즈를 가져오도록 확장할 수 있습니다.
 */
object QuizManager {

    // 퀴즈 데이터를 표현하는 데이터 클래스 (문제, 정답)
    data class Quiz(
        val question: String, // 퀴즈 질문
        val answer: Boolean  // 퀴즈 정답 (true: O, false: X)
    )

    // 더미 퀴즈 데이터 리스트
    private val quizzes = listOf(
        Quiz("물은 하루에 8잔 이상 마시는 것이 건강에 좋다.", true),
        Quiz("아침 식사는 건강에 중요하지 않다.", false),
        Quiz("꾸준한 걷기 운동은 심장 건강에 도움이 된다.", true)
    )

    /**
     * 퀴즈 리스트에서 무작위로 하나의 퀴즈를 반환합니다.
     * @return Quiz 객체
     */
    fun getRandomQuiz(): Quiz {
        return quizzes.random()
    }
}
