package com.example.proyecto.data.local

import android.content.ContentValues
import android.content.Context
import androidx.annotation.RawRes
import androidx.room.Database
import androidx.room.OnConflictStrategy
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.proyecto.R
import org.json.JSONArray

@Database(entities = [PetEntity::class, ShelterEntity::class], version = 1, exportSchema = false)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun petDao(): PetDao

    abstract fun shelterDao(): ShelterDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val appContext = context.applicationContext
                val instance = Room.databaseBuilder(
                    appContext,
                    AppDatabase::class.java,
                    "adoptapet_database"
                ).addCallback(object : Callback() {
                    override fun onCreate(db: SupportSQLiteDatabase) {
                        super.onCreate(db)
                        insertInitialShelters(appContext, db)
                        insertInitialPets(appContext, db)
                    }
                }).build()
                INSTANCE = instance
                instance
            }
        }

        private fun readRaw(context: Context, @RawRes resId: Int): String {
            return context.resources.openRawResource(resId).bufferedReader().use { it.readText() }
        }

        private fun insertInitialShelters(context: Context, db: SupportSQLiteDatabase) {
            val array = JSONArray(readRaw(context, R.raw.shelters))
            for (i in 0 until array.length()) {
                val item = array.getJSONObject(i)
                val values = ContentValues().apply {
                    put("id", item.getLong("id"))
                    put("name", item.getString("name"))
                    put("phone", item.getString("phone"))
                    put("address", item.getString("address"))
                    put("latitude", item.getDouble("latitude"))
                    put("longitude", item.getDouble("longitude"))
                }
                db.insert("shelters", OnConflictStrategy.REPLACE, values)
            }
        }

        private fun insertInitialPets(context: Context, db: SupportSQLiteDatabase) {
            val array = JSONArray(readRaw(context, R.raw.pets))
            for (i in 0 until array.length()) {
                val item = array.getJSONObject(i)
                val values = ContentValues().apply {
                    put("id", item.getLong("id"))
                    put("name", item.getString("name"))
                    put("species", item.getString("species"))
                    put("ageYears", item.getInt("ageYears"))
                    put("size", item.getString("size"))
                    put("breed", item.optString("breed", ""))
                    put("description", item.getString("description"))
                    putNull("photoUri")
                    put("status", item.getString("status"))
                    put("shelterId", item.getLong("shelterId"))
                }
                db.insert("pets", OnConflictStrategy.REPLACE, values)
            }
        }
    }
}
