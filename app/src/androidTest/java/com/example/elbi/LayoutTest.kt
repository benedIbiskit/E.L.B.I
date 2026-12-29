package com.example.elbi

import android.view.View
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.android.material.bottomnavigation.BottomNavigationView
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LayoutTest {
    @Test fun homeAndMenuSurviveRecreation() {
        ActivityScenario.launch(MainActivity::class.java).use { screen ->
            screen.recreate()
            screen.onActivity { activity ->
                assertTrue(activity.findViewById<View>(R.id.climate_card).isShown)
                assertEquals(5, activity.findViewById<BottomNavigationView>(R.id.bottom_navigation).menu.size())
            }
        }
    }

    @Test fun screensAndCardsInflate() {
        ActivityScenario.launch(MainActivity::class.java).use { screen ->
            screen.onActivity { activity ->
                val layouts = listOf(
                    R.layout.fragment_home, R.layout.fragment_add, R.layout.fragment_elbi,
                    R.layout.fragment_scenarios, R.layout.fragment_settings,
                    R.layout.card_add_device, R.layout.card_add_room, R.layout.card_climate,
                    R.layout.card_curtains, R.layout.card_edit_curtains, R.layout.card_edit_device,
                    R.layout.card_edit_humidity, R.layout.card_edit_lighting, R.layout.card_edit_motion,
                    R.layout.card_edit_temperature, R.layout.card_lighting, R.layout.card_thermostat
                )
                for (id in layouts) {
                    assertNotNull(activity.layoutInflater.inflate(id, android.widget.FrameLayout(activity), false))
                }
            }
        }
    }
}
