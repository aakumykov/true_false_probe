package com.github.aakumykov.qwerty_lib

import android.util.Log

class QwertyLib {
    fun work() {
        Log.d(TAG, "work(v0.0.1")
    }
    companion object {
        val TAG: String = QwertyLib::class.java.simpleName
    }
}