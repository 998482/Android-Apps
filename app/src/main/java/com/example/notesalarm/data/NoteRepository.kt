package com.example.notesalarm.data

import kotlinx.coroutines.flow.Flow


class NoteRepository(private val dao: NoteDao) {

    // Notes ko database se laane ke liye
     fun getNotes() : Flow<List<Note>> {
        return dao.getNotes()   // DAO ka getNotes call karke list return kar do
    }

    // Naya note database me add karne ke liye
    suspend fun insert(note: Note): Long {
       return dao.insertNote(note)    // DAO ka insertNote call karke note insert kar do
    }

    // Note delete karne ke liye
    suspend fun delete(note: Note) {
        dao.deleteNote(note)    // DAO ka deleteNote call karke note delete kar do
    }

}
