package com.hao.technews.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "categories", indices = [Index("slug", unique = true)])
data class CategoryEntity(
        @PrimaryKey @ColumnInfo(name = "id") val id: String,
        @ColumnInfo(name = "name") val name: String,
        @ColumnInfo(name = "slug") val slug: String,
        @ColumnInfo(name = "description") val description: String? = null,
        @ColumnInfo(name = "icon_url") val iconUrl: String? = null,
        @ColumnInfo(name = "article_count") val articleCount: Int = 0,
)
