package ai.elimu.analytics.db.converter

import androidx.room.TypeConverter

class IntListConverter {
    @TypeConverter
    fun fromString(value: String?): List<Int>? {
        return value?.split(",")?.filter { it.isNotEmpty() }?.map { it.toInt() }
    }

    @TypeConverter
    fun fromList(list: List<Int>?): String? {
        return list?.joinToString(separator = ",")
    }
}
