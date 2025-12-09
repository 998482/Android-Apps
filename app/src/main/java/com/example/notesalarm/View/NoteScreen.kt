package com.example.notesalarm.View

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.notesalarm.View.NoteViewModel
import com.example.notesalarm.data.Note
import com.example.notesalarm.ui.theme.BlackCo
import com.example.notesalarm.ui.theme.GreyCo
import com.example.notesalarm.ui.theme.Redc

@Composable
fun NotesScreen(navController: NavController, viewModel: NoteViewModel) {

    // Collect notes from ViewModel
    var showSmart by remember { mutableStateOf(false) }

    val notes = viewModel.notes.collectAsState(initial = emptyList())

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                contentColor = Color.White,
                containerColor = Redc,
                shape = RoundedCornerShape(corner = CornerSize(100.dp)),
                onClick = {
                    // Navigate to Add Note screen
                    navController.navigate("add")
                }
            ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Add Note", tint = Color.White)
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(BlackCo)
        ) {
            Column(modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
            ) {

                Text(
                    text = "Your Notes",
                    style = TextStyle(
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                )

                Spacer(modifier = Modifier.height(10.dp))

                LazyColumn {
                    items(notes.value) { note ->
                        NoteCard(note = note, onClick = {
                            // Navigate to Edit/View screen
                            navController.navigate("edit/${note.id}")
                        })
                    }
                }
            }
        }
    }
}

@Composable
fun NoteCard(note: Note, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(8.dp),
        colors = CardDefaults.cardColors(containerColor = GreyCo)
    ) {
        Box(modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
        ) {

            Column(modifier = Modifier.padding(5.dp)) {

                Text(
                    text = note.title,
                    style = TextStyle(
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = note.desc,
                    style = TextStyle(
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Normal,
                        color = Color.White
                    )
                )

                if (note.reminderTime != null) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Reminder Set",
                        style = TextStyle(
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.Yellow
                        )
                    )
                }
            }

            Icon(
                imageVector = Icons.Default.MoreVert,
                contentDescription = "More",
                tint = Color.White,
                modifier = Modifier.align(Alignment.TopEnd)
            )
        }
    }
}
