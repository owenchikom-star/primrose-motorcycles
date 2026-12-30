package com.owen.shared

import androidx.compose.runtime.remember
import androidx.compose.ui.window.ComposeUIViewController
import com.owen.shared.App
import com.owen.shared.databaseBuilder.getDatabaseBuilder
import com.owen.shared.model.getRoomDatabase

@Suppress("unused")
fun mainViewController() = ComposeUIViewController {
    val dao = remember { getRoomDatabase(getDatabaseBuilder()).jobCardDao() }
    App(dao)
}