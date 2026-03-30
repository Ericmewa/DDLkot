package com.diplomatsdrycleaners.laundry

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.diplomatsdrycleaners.laundry.ui.DiplomatsApp
import com.diplomatsdrycleaners.laundry.ui.theme.DiplomatsLaundryTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DiplomatsLaundryTheme {
                DiplomatsApp()
            }
        }
    }
}
