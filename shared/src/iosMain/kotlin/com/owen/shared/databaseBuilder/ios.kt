package com.owen.shared.databaseBuilder

import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.driver.NativeSQLiteDriver
import com.owen.shared.model.AppDatabase
import kotlinx.cinterop.ExperimentalForeignApi
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSUserDomainMask

@OptIn(ExperimentalForeignApi::class)
fun getDatabaseBuilder(): RoomDatabase.Builder<AppDatabase> {
    val documentDirectory = NSFileManager.defaultManager.URLForDirectory(
        NSDocumentDirectory, NSUserDomainMask, null, true, null
    )!!
    val dbFile = documentDirectory.path + "/job_card_database"
    return Room.databaseBuilder<AppDatabase>(dbFile)
        .setDriver(NativeSQLiteDriver())
        .fallbackToDestructiveMigration(dropAllTables = true)
}