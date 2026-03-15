package com.example.bocchi.database.criminal

import androidx.room.Dao
import androidx.room.Query
import java.util.UUID

// 数据库表访问对象（又叫DAO）：
// 定义了各种数据库操作函数的一个接口
@Dao
interface CrimeDao {
    @Query("SELECT * FROM crime")
    fun getCrimes(): List<Crime>

    @Query("SELECT * FROM crime WHERE id=(:id)")
    fun getCrime(id: UUID): Crime?
}