package com.example.elbi

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.addCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val navigation = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        val current = supportFragmentManager.findFragmentById(R.id.fragment_container)
        val backToHome = onBackPressedDispatcher.addCallback(this, enabled = current !is HomeFragment) {
            navigation.selectedItemId = R.id.nav_home
        }
        navigation.setOnItemReselectedListener { }
        navigation.setOnItemSelectedListener { item ->
            val destination = when (item.itemId) {
                R.id.nav_home -> HomeFragment::class.java
                R.id.nav_add_device -> AddFragment::class.java
                R.id.nav_assistant -> ElbiFragment::class.java
                R.id.nav_scenarios -> ScenariosFragment::class.java
                R.id.nav_settings -> SettingsFragment::class.java
                else -> return@setOnItemSelectedListener false
            }
            val manager = supportFragmentManager
            if (manager.isStateSaved) return@setOnItemSelectedListener false
            if (!destination.isInstance(manager.findFragmentById(R.id.fragment_container))) {
                manager.beginTransaction()
                    .setReorderingAllowed(true)
                    .replace(R.id.fragment_container, destination, null)
                    .commitNow()
            }
            backToHome.isEnabled = item.itemId != R.id.nav_home
            true
        }
    }
}
