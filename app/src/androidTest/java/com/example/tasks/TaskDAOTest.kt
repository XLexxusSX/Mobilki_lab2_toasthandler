package com.example.tasks

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.tasks.data.Task
import com.example.tasks.data.TaskDAO
import com.example.tasks.data.TasksDatabase
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.io.IOException

@RunWith(AndroidJUnit4::class)
class TaskDAOTest {

    private lateinit var taskDAO: TaskDAO
    private lateinit var tasksDatabase: TasksDatabase

    private val task1 = Task(
        id = 1,
        title = "Лабораторная",
        description = "Сдать отчёт",
        dateInDay = 20_000L,
        timeMinutes = 600
    )

    private val task2 = Task(
        id = 2,
        title = "Покупки",
        description = "Молоко",
        dateInDay = 20_001L,
        timeMinutes = 900
    )

    @Before
    fun createDb() {
        val context: Context = ApplicationProvider.getApplicationContext()

        tasksDatabase = Room.inMemoryDatabaseBuilder(context, TasksDatabase::class.java)
            .allowMainThreadQueries()
            .build()

        taskDAO = tasksDatabase.taskDAO()
    }

    @After
    @Throws(IOException::class)
    fun closeDb() {
        tasksDatabase.close()
    }

    private suspend fun addOneTaskToDb() {
        taskDAO.insert(task1)
    }

    private suspend fun addTwoTasksToDb() {
        taskDAO.insert(task1)
        taskDAO.insert(task2)
    }

    @Test
    @Throws(Exception::class)
    fun daoInsert_insertsTaskIntoDB() = runBlocking {
        addOneTaskToDb()

        val tasks = taskDAO.byDateAsc(task1.dateInDay).first()
        assertEquals(task1, tasks[0])
    }

    @Test
    @Throws(Exception::class)
    fun daoGetTasksByDate_returnsTasksFromDB() = runBlocking {
        addTwoTasksToDb()

        val dayOneTasks = taskDAO.byDateAsc(task1.dateInDay).first()
        val dayTwoTasks = taskDAO.byDateAsc(task2.dateInDay).first()

        assertEquals(task1, dayOneTasks[0])
        assertEquals(task2, dayTwoTasks[0])
    }

    @Test
    @Throws(Exception::class)
    fun daoUpdate_updatesTaskInDB() = runBlocking {
        addOneTaskToDb()

        val updated = task1.copy(title = "Обновлено")
        taskDAO.update(updated)

        val task = taskDAO.getTask(task1.id).first()
        assertEquals("Обновлено", task?.title)
    }

    @Test
    @Throws(Exception::class)
    fun daoDelete_removesTaskFromDB() = runBlocking {
        addOneTaskToDb()
        taskDAO.delete(task1)

        val tasks = taskDAO.byDateAsc(task1.dateInDay).first()
        assertEquals(0, tasks.size)
    }
}
