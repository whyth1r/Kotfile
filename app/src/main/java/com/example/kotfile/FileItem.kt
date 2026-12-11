package com.example.kotfile

import java.io.File

data class FileItem(
    val name: String,
    val path: String,
    val isDirectory: Boolean,
    val size: Long,
    val lastModified: Long
)

fun File.toItem() = FileItem(name, absolutePath, isDirectory, length(), lastModified())