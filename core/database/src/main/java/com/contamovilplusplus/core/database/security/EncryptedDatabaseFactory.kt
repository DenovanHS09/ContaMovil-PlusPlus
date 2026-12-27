package com.contamovilplusplus.core.database.security

import android.content.Context
import androidx.room3.Room
import com.contamovilplusplus.core.database.ContaMovilDatabase
import net.zetetic.database.sqlcipher.driver.SQLCipherDriver
import java.io.Closeable
import java.io.File

/**
 * Sesión de base de datos cifrada.
 *
 * SQLCipherDriver conserva la referencia al arreglo de la clave mientras
 * abre conexiones. Por eso el material permanece vivo hasta cerrar Room.
 */
class EncryptedDatabaseSession internal constructor(
    val database: ContaMovilDatabase,
    private val keyMaterial: ByteArray
) : Closeable {
    override fun close() {
        try {
            database.close()
        } finally {
            keyMaterial.fill(0)
        }
    }
}

/** Abre Room 3 sobre SQLCipher con una clave protegida por Android Keystore. */
class EncryptedDatabaseFactory(context: Context) {
    private val appContext = context.applicationContext

    fun open(): EncryptedDatabaseSession {
        System.loadLibrary("sqlcipher")

        val databaseFile: File =
            appContext.getDatabasePath(ContaMovilDatabase.FILE_NAME)
        val keyManager = DatabaseKeyManager(appContext)
        val databaseKey = keyManager.readDatabaseKey()
            ?: keyManager.recoverInterruptedCreation(databaseFile)
            ?: keyManager.createDatabaseKey()

        return try {
            val driver = SQLCipherDriver(databaseKey, null, null)
            val database = Room.databaseBuilder(
                appContext,
                ContaMovilDatabase::class.java,
                databaseFile.absolutePath
            ).setDriver(driver).build()

            EncryptedDatabaseSession(database, databaseKey)
        } catch (error: Throwable) {
            databaseKey.fill(0)
            throw error
        }
    }
}
