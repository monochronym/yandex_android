package com.borisov.notes.presentation.note_edit

import com.borisov.notes.presentation.NoteEntity

data class NoteEditUiState(
    var note: NoteEntity = NoteEntity(),
    val canSave: Boolean = false,
    val isLoading: Boolean = false
)
