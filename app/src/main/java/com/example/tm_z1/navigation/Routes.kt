package com.example.tm_z1.navigation

import com.example.tm_z1.domain.CalcMode

sealed class Screen(val route: String) {
    data object Start : Screen("start")
    data object About : Screen("about")

    data object Calculator : Screen("calc/{mode}") {
        const val ARG_MODE = "mode"

        fun buildRoute(mode: CalcMode): String {
            return if (mode == CalcMode.ADVANCED) {
                "calc/advanced"
            } else {
                "calc/simple"
            }
        }
    }
}