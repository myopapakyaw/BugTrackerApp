package com.myopapakyaw.bugtracker


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tickets")
data class Ticket(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val description: String,
    val priority: String,
    val status: String,
    val creationDate: Long,
    val isSynced: Boolean = false // For offline tracking
)