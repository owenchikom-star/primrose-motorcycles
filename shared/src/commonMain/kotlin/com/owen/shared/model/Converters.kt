package com.owen.shared.model



import androidx.room.TypeConverter

class Converters {
    @TypeConverter fun fromJobStatus(v: JobStatus): String = v.name
    @TypeConverter fun toJobStatus(v: String): JobStatus = try { JobStatus.valueOf(v) } catch (e: Exception) { JobStatus.OPEN }
}