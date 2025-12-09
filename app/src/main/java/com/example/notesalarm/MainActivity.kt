package com.example.notesalarm

import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.notesalarm.View.AddNoteScreen
import com.example.notesalarm.View.NoteViewModel
import com.example.notesalarm.View.NotesScreen
import com.example.notesalarm.View.SplashScreen
import com.example.notesalarm.ui.theme.NotesAlarmTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        createNotificationChannel()
        enableEdgeToEdge()
        setContent {

            val vm: NoteViewModel = viewModel()

            val nav = rememberNavController()

            NavHost(nav, startDestination = "splash") {
                composable("splash") { SplashScreen(nav)  }

                composable("home") { NotesScreen(nav, vm) }
                composable("add") { AddNoteScreen(nav, vm) }
            }

            }
        }
    private fun createNotificationChannel() {
        val channel = NotificationChannel(
            "notes_channel",
            "Notes Reminder",
            NotificationManager.IMPORTANCE_HIGH
        )

        val manager = getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(channel)
    }
    }
