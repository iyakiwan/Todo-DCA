package com.dicoding.todoapp.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.dicoding.todoapp.R
import com.dicoding.todoapp.utils.DB_NAME
import com.dicoding.todoapp.utils.KEY_TASKS
import com.dicoding.todoapp.utils.ONE
import com.dicoding.todoapp.utils.TitleColumnTask.COMPLETED
import com.dicoding.todoapp.utils.TitleColumnTask.DESCRIPTION
import com.dicoding.todoapp.utils.TitleColumnTask.DUE_DATE
import com.dicoding.todoapp.utils.TitleColumnTask.ID
import com.dicoding.todoapp.utils.TitleColumnTask.TITLE
import com.dicoding.todoapp.utils.ZERO
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.io.BufferedReader
import java.io.IOException
import java.io.InputStreamReader
import java.util.concurrent.Executors

//TODO 3 : Define room database class and prepopulate database using JSON
@Database(entities = [Task::class], version = ONE, exportSchema = false)
abstract class TaskDatabase : RoomDatabase() {

    abstract fun taskDao(): TaskDao

    companion object {

        @Volatile
        private var INSTANCE: TaskDatabase? = null

        fun getInstance(context: Context): TaskDatabase = INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                TaskDatabase::class.java,
                DB_NAME
            ).addCallback(
                object : Callback() {
                    override fun onCreate(db: SupportSQLiteDatabase) {
                        super.onCreate(db)
                        INSTANCE?.let { database ->
                            Executors.newSingleThreadScheduledExecutor().execute {
                                fillWithStartingData(
                                    context.applicationContext,
                                    database.taskDao()
                                )
                            }
                        }
                    }
                }
            ).build()
            INSTANCE = instance
            instance
        }


        private fun fillWithStartingData(context: Context, dao: TaskDao) {
            val task = loadJsonArray(context)
            try {
                if (task != null) {
                    for (i in ZERO until task.length()) {
                        val item = task.getJSONObject(i)
                        dao.insertAll(
                            Task(
                                item.getInt(ID),
                                item.getString(TITLE),
                                item.getString(DESCRIPTION),
                                item.getLong(DUE_DATE),
                                item.getBoolean(COMPLETED)
                            )
                        )
                    }
                }
            } catch (exception: JSONException) {
                exception.printStackTrace()
            }
        }

        private fun loadJsonArray(context: Context): JSONArray? {
            val builder = StringBuilder()
            val `in` = context.resources.openRawResource(R.raw.task)
            val reader = BufferedReader(InputStreamReader(`in`))
            var line: String?
            try {
                while (reader.readLine().also { line = it } != null) {
                    builder.append(line)
                }
                val json = JSONObject(builder.toString())
                return json.getJSONArray(KEY_TASKS)
            } catch (exception: IOException) {
                exception.printStackTrace()
            } catch (exception: JSONException) {
                exception.printStackTrace()
            }
            return null
        }

    }
}
