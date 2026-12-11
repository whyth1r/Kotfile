package com.example.kotfile

import android.os.Environment
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.io.File

data class FileUiState(
    val currentPath: String = "",
    val files: List<FileItem> = emptyList(),
    val loading: Boolean = false
)

class FileViewModel : ViewModel() {
    private val repo = FileRepository()
    private val root = Environment.getExternalStorageDirectory()

    private val _state = MutableStateFlow(FileUiState())
    val state: StateFlow<FileUiState> = _state

    fun open(path: String = root.absolutePath) {
        viewModelScope.launch {
            _state.value = _state.value.copy(loading = true)
            val files = repo.list(File(path))
            _state.value = FileUiState(path, files, false)
        }
    }

    fun goUp(): Boolean {
        val current = File(_state.value.currentPath)
        if (current.absolutePath == root.absolutePath) return false
        current.parentFile?.let { open(it.absolutePath) }
        return true
    }
}