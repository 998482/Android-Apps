package com.example.notesalarm.View



import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.example.notesalarm.Alarm.AlarmScheduler
import com.example.notesalarm.data.Note
import com.example.notesalarm.data.NoteDatabase
import com.example.notesalarm.data.NoteRepository
import kotlinx.coroutines.launch

class NoteViewModel(app: Application) : AndroidViewModel(app) {

    private val database = Room.databaseBuilder(
        app,
        NoteDatabase::class.java,
        "notes.db"
    ).build()

    private val repo = NoteRepository(database.noteDao())
    private val alarmScheduler = AlarmScheduler(app)

    val notes = repo.getNotes()

    fun addNote(title: String, desc: String, reminderTime: Long?) {
        viewModelScope.launch {

            // 1) Create note WITHOUT ID
            val note = Note(
                title = title,
                desc = desc,
                reminderTime = reminderTime
            )

            // 2) Insert and get generated ID
            val id = repo.insert(note).toInt()

            // 3) If reminder set → schedule alarm using final ID
            if (reminderTime != null) {
                alarmScheduler.scheduleReminder(
                    noteId = id,
                    time = reminderTime,
                    title = title,
                    desc = desc
                )
            }
        }
    }

    fun deleteNote(note: Note) = viewModelScope.launch {
        repo.delete(note)
    }
}
