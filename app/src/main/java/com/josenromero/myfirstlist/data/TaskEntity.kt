package com.josenromero.myfirstlist.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.josenromero.myfirstlist.domain.Category
import com.josenromero.myfirstlist.domain.Task
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = false) val id: String,
    val title: String,
    val description: String?,
    val category: Int?,
    @ColumnInfo(name = "is_completed") val isCompleted: Boolean,
    val data: Long
) {

    fun toTask(): Task {
        return Task(
            id = id,
            title = title,
            description = description,
            category = category?.let { Category.fromOrdinal(it) }, // category is Int, then converter to Category
            isCompleted = isCompleted,
            // date is Long, then date converter to LocalDateTime
            date = LocalDateTime.ofInstant(Instant.ofEpochMilli(data), ZoneId.systemDefault())
        )
    }

    companion object{

        fun fromTask(task: Task): TaskEntity {
            return TaskEntity(
                id = task.id,
                title = task.title,
                description = task.description,
                category = task.category?.ordinal, // ordinal (Int)
                isCompleted = task.isCompleted,
                // data is LocalDateTime, then date converter to Long
                data = task.date.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()
            )
        }

    }
}
