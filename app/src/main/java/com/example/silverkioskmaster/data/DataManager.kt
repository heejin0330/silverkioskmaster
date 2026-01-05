package com.example.silverkioskmaster.data

import android.content.Context
import android.content.SharedPreferences
import com.example.silverkioskmaster.data.UserProgress
import com.google.gson.Gson

/**
 * SharedPreferences를 사용하여 사용자 진행 상태를 관리하는 싱글톤 객체입니다.
 */
object DataManager {

    private const val PREFS_NAME = "SeniorKioskMasterPrefs"
    private const val KEY_USER_PROGRESS = "user_progress"

    private lateinit var prefs: SharedPreferences
    private val gson = Gson()

    /**
     * DataManager를 초기화합니다. Application 클래스에서 한 번만 호출해야 합니다.
     * @param context Application context
     */
    fun init(context: Context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    /**
     * 사용자 진행 상태를 SharedPreferences에 저장합니다.
     * @param userProgress 저장할 UserProgress 객체.
     */
    fun saveUserProgress(userProgress: UserProgress) {
        val json = gson.toJson(userProgress)
        prefs.edit().putString(KEY_USER_PROGRESS, json).apply()
    }

    /**
     * SharedPreferences에서 사용자 진행 상태를 불러옵니다.
     * @return 저장된 UserProgress 객체. 저장된 데이터가 없으면 기본값으로 새 객체를 반환합니다.
     */
    fun loadUserProgress(): UserProgress {
        val json = prefs.getString(KEY_USER_PROGRESS, null)
        return if (json != null) {
            gson.fromJson(json, UserProgress::class.java)
        } else {
            UserProgress() // 기본값 반환
        }
    }
}
