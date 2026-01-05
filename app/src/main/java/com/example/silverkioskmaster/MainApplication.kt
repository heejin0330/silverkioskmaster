package com.example.silverkioskmaster

import android.app.Application
import com.example.silverkioskmaster.data.DataManager

/**
 * 앱의 전역 상태를 관리하고 초기화 작업을 수행하는 Application 클래스입니다.
 */
class MainApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        
        // DataManager 초기화
        DataManager.init(this)
    }
}
