package com.example.silverkioskmaster.data

/**
 * 사용자의 게임 진행 상태를 나타내는 데이터 클래스입니다.
 *
 * @property currentLevel 현재 레벨.
 * @property experience 현재 경험치.
 * @property stamps 퀴즈를 풀고 얻은 칭찬 스탬프 개수.
 */
data class UserProgress(
    val currentLevel: Int = 1,
    val experience: Int = 0,
    val stamps: Int = 0
)
