package edu.sdgku.wearfitness.ui.dashboard

import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass

fun WindowWidthSizeClass.isWide(): Boolean {
    return this != WindowWidthSizeClass.Compact
}

fun WindowWidthSizeClass.label(): String {
    return when (this) {
        WindowWidthSizeClass.Compact -> "Compact" // Phone
        WindowWidthSizeClass.Medium -> "Medium" // Tablet
        else -> "Expanded" // Desktop/Laptop
    }
}
