package com.example.bocchi.database.criminal

import android.content.Context
import androidx.room.Room
import java.util.UUID

private const val DATABASE_NAME = "crime-database"

// CrimeRepository是个单例（singleton）
// 整个 App 里只会有一个 CrimeRepository 对象
// 仓库类封装了从单个或多个数据源访问数据的一套逻辑。
// 它决定如何读取和保存数据，无论是从本地数据库，还是远程服务器。

// private constructor
// 构造函数是私有的；所以外部不能这样创建对象：
class CrimeRepository private constructor(context: Context) {
    companion object {
        private var INSTANCE: CrimeRepository? = null
        fun initialize(context: Context) {
            if (INSTANCE == null) {
                // 只有类自己能创建对象
                INSTANCE = CrimeRepository(context)
            }
        }

        // 获取单例对象的方法
        fun get(): CrimeRepository {
            return INSTANCE ?: throw IllegalStateException("CrimeRepository must be initialized")
        }
    }

    private val database: CrimeDatabase = Room.databaseBuilder(
        context.applicationContext,
        CrimeDatabase::class.java,
        DATABASE_NAME
    ).build()

    private val crimeDao = database.crimeDao()

    fun getCrimes(): List<Crime> = crimeDao.getCrimes()

    fun getCrime(id: UUID): Crime? = crimeDao.getCrime(id)
}