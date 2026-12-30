package com.owen.primrosemotorcycles

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.google.firebase.auth.FirebaseAuth
import com.owen.primrosemotorcycles.ui.theme.PrimroseBackground
import com.owen.primrosemotorcycles.ui.theme.PrimroseMotorcyclesTheme
import com.owen.primrosemotorcycles.userInterface.auth.AuthScreen
import com.owen.primrosemotorcycles.userInterface.jobcardList.JobCardSection
import com.owen.shared.App
import dagger.hilt.android.AndroidEntryPoint
import com.owen.shared.databaseBuilder.getDatabaseBuilder
import com.owen.shared.model.getRoomDatabase

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PrimroseMotorcyclesTheme {
                PrimroseBackground {
                    var isAuthenticated by remember {
                        mutableStateOf(FirebaseAuth.getInstance().currentUser != null)
                    }
                    val windowSizeClass = calculateWindowSizeClass(this)

                    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                        if (isAuthenticated) {
                            val dao = remember {
                                getRoomDatabase(getDatabaseBuilder(applicationContext)).jobCardDao()
                            }
                            Box(modifier = Modifier.padding(innerPadding)) {
                                App(dao)
                            }
                        } else {
                            AuthScreen { isAuthenticated = true }
                        }
                    }
                }
            }
        }
    }
}
