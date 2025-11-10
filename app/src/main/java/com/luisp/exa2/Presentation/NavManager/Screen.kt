package com.luisp.exa2.Presentation.NavManager

sealed class Screen(val route: String) {
    object Dashboard : Screen("dashboard")
    object Theme : Screen("theme")
    object UserForm : Screen("user_form")
    object Notes : Screen("notes")
}