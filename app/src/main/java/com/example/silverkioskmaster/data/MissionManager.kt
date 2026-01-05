package com.example.silverkioskmaster.data

/**
 * 게임 미션을 관리하는 싱글톤 객체입니다.
 */
object MissionManager {

    // MVP 단계에서는 레벨 1 미션만 하드코딩합니다.
    private val missions = listOf(
        Mission(
            level = 1,
            description = "따뜻한 아메리카노 1잔을 주문해 주세요.",
            requiredItem = "americano",
            requiredOption = "hot"
        )
        // TODO: Add missions for other levels here
    )

    /**
     * 지정된 레벨에 해당하는 미션을 반환합니다.
     * @param level 가져올 미션의 레벨.
     * @return 해당 레벨의 Mission 객체. 없으면 null을 반환.
     */
    fun getMissionForLevel(level: Int): Mission? {
        return missions.find { it.level == level }
    }
}
