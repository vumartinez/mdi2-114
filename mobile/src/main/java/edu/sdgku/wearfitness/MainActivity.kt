package edu.sdgku.wearfitness

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import edu.sdgku.wearfitness.shared.data.FirebaseRepository
import edu.sdgku.wearfitness.ui.dashboard.PhoneCompanionApp

class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val repository = FirebaseRepository()
        setContent {
            val widthSizeClass = calculateWindowSizeClass(this).widthSizeClass
            MaterialTheme {
                PhoneCompanionApp(
                    repository = repository,
                    widthSizeClass = widthSizeClass
                )
            }
        }
    }
}
