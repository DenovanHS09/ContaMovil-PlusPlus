package com.contamovilplusplus.core.database

import androidx.room3.Dao
import androidx.room3.Database
import androidx.room3.Entity
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.PrimaryKey
import androidx.room3.Query
import androidx.room3.RoomDatabase

@Entity(tableName = "app_metadata")
data class AppMetadataEntity(
    @PrimaryKey val key: String,
    val value: String
)

@Dao
interface AppMetadataDao {
    @Query("SELECT value FROM app_metadata WHERE key = :key LIMIT 1")
    suspend fun getValue(key: String): String?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun put(entity: AppMetadataEntity)
}

@Database(
    entities = [AppMetadataEntity::class],
    version = 1,
    exportSchema = true
)
abstract class ContaMovilDatabase : RoomDatabase() {
    abstract fun metadataDao(): AppMetadataDao
    companion object {
        const val FILE_NAME = "contamovil-plusplus.db"
    }
}
