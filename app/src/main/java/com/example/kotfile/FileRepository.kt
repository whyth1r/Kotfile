package com.example.kotfile

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

class FileRepository {
    suspend fun list(dir: File): List<FileItem> = withContext(Dispatchers.IO) {
        dir.listFiles()
            ?.map { it.toItem() }
            ?.sortedWith(
                compareByDescending<FileItem> { it.isDirectory }
                    .thenBy { it.name.lowercase() }
            )
            ?:emptyList()
    }
}