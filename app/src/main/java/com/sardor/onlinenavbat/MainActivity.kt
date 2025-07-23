package com.sardor.onlinenavbat

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.sardor.onlinenavbat.ui.SignIn
import androidx.appcompat.app.AppCompatDelegate


class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container_view, SignIn())
                .commit()
        }

    }
}