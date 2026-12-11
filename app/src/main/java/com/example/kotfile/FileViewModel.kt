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

class FileViewModel