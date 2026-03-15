package com.example.bocchi.database.criminal

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date
import java.util.UUID

// Room基于你定义的实体为应用构建数据库表。
// 实体是你创建的模型类，使用@Entity注解。
@Entity
data class Crime(
    @PrimaryKey val id: UUID = UUID.randomUUID(),
    var title: String = "",
    var date: Date = Date(),
    var isSolved: Boolean = false,
    var requiresPolice: Boolean = false
)