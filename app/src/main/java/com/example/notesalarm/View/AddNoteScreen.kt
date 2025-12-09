package com.example.notesalarm.View

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddTask
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.notesalarm.Alarm.AlarmScheduler
import com.example.notesalarm.View.NoteViewModel
import com.example.notesalarm.ui.theme.GreyCo
import com.example.notesalarm.ui.theme.Redc
import kotlinx.coroutines.launch
import java.util.*

@Composable
fun AddNoteScreen(nav: NavController, vm: NoteViewModel) {

    val scope = rememberCoroutineScope()
    val scheduler = AlarmScheduler(nav.context)

    var title by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }
    var reminderTime by remember { mutableStateOf<Long?>(null) }

    val cal = Calendar.getInstance()

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                containerColor = Redc,
                contentColor = Color.White,
                shape = RoundedCornerShape(corner = CornerSize(100.dp)),
                onClick = {
                    if (title.isNotBlank() && desc.isNotBlank()) {
                        scope.launch {
                            vm.addNote(title, desc, reminderTime)

                            // Schedule reminder if set
                            reminderTime?.let { time ->
                                vm.addNote(title, desc, reminderTime)

                            }

                            // Reset fields
                            title = ""
                            desc = ""
                            reminderTime = null

                            // Navigate back
                            nav.popBackStack()
                        }
                    }
                }
            ) {
                Icon(Icons.Default.AddTask, contentDescription = "Save Note")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize()
        ) {

            // Title input
            TextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Title", color = Color.White) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = GreyCo,
                    unfocusedContainerColor = GreyCo,
                    focusedTextColor = Color.White,      // ✔ text visible
                    unfocusedTextColor = Color.White   ,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )




            Spacer(Modifier.height(16.dp))

            // Description input
            TextField(
                value = desc,
                onValueChange = { desc = it },
                label = { Text("Description", color = Color.White) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                shape = RoundedCornerShape(10.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = GreyCo,
                    unfocusedContainerColor = GreyCo,
                    focusedTextColor = Color.White,      // ✔ text visible
                    unfocusedTextColor = Color.White,
                            focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )

            Spacer(Modifier.height(16.dp))

            // Reminder Button
            Button(
                onClick = {
                    DatePickerDialog(
                        nav.context,
                        { _, yr, mn, day ->
                            TimePickerDialog(
                                nav.context,
                                { _, hr, min ->
                                    cal.set(yr, mn, day, hr, min)
                                    reminderTime = cal.timeInMillis
                                },
                                cal.get(Calendar.HOUR_OF_DAY),
                                cal.get(Calendar.MINUTE),
                                false
                            ).show()
                        },
                        cal.get(Calendar.YEAR),
                        cal.get(Calendar.MONTH),
                        cal.get(Calendar.DAY_OF_MONTH)
                    ).show()
                },
                colors = ButtonDefaults.buttonColors(containerColor = Redc)
            ) {
                Text(text = if (reminderTime != null) "Reminder Set" else "Set Reminder", color = Color.White)
            }

            // Optional: show selected reminder time
            reminderTime?.let {
                Spacer(Modifier.height(8.dp))
                Text("Reminder selected!", color = Color.Black)
            }

            Spacer(Modifier.height(20.dp))
            Text("Click the FAB to save the note", color = Color.Black)
        }
    }
}
