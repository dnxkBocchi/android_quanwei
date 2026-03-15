package com.example.bocchi.database.criminal

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

// @Database注解告诉Room，CrimeDatabase类就是应用里的数据库
// 第一个参数是实体类集合
@Database(entities = [Crime::class], version = 1)
@TypeConverters(CrimeTypeConverters::class)
abstract class CrimeDatabase : RoomDatabase() {
    // 把DAO类和数据库类关联起来
    abstract fun crimeDao(): CrimeDao
}