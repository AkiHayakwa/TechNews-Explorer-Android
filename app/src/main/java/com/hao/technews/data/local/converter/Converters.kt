package com.hao.technews.data.local.converter

import androidx.room.TypeConverter
import java.time.Instant

class Converters {

    // ── Instant ↔ Long ────────────────────────────────────────────────────────

    @TypeConverter fun instantToLong(instant: Instant?): Long? = instant?.toEpochMilli()

    @TypeConverter
    fun longToInstant(value: Long?): Instant? = value?.let { Instant.ofEpochMilli(it) }

    // ── List<String> ↔ String (comma-separated) ───────────────────────────────

    @TypeConverter
    fun listToString(list: List<String>?): String? = list?.joinToString(separator = "|||")

    @TypeConverter
    fun stringToList(value: String?): List<String>? =
            value?.split("|||")?.filter { it.isNotEmpty() }
}
