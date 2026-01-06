package com.example.silverkioskmaster.data

/**
 * 각 레벨의 미션 내용을 정의하는 데이터 클래스입니다.
 * @param level 해당 미션의 레벨.
 * @param description 화면에 표시될 미션 설명 텍스트.
 * @param requiredItem 주문해야 할 아이템의 ID.
 * @param requiredOption 선택해야 할 옵션. (예: "hot", "ice")
 */
data class Mission(
    val level: Int,
    val description: String,
    val itemName: String,
    val requiredItem: String,
    val requiredOption: String
)
