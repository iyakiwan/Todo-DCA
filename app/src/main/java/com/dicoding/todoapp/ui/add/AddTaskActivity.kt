package com.dicoding.todoapp.ui.add

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.dicoding.todoapp.R
import com.dicoding.todoapp.data.Task
import com.dicoding.todoapp.ui.ViewModelFactory
import com.dicoding.todoapp.utils.DatePickerFragment
import com.dicoding.todoapp.utils.PATTERN_DATE
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class AddTaskActivity : AppCompatActivity(), DatePickerFragment.DialogDateListener {
    private lateinit var addTaskViewModel: AddTaskViewModel
    private var dueDateMillis: Long = System.currentTimeMillis()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_task)

        supportActionBar?.title = getString(R.string.add_task)

        val factory = ViewModelFactory.getInstance(this)
        addTaskViewModel = ViewModelProvider(this, factory)[AddTaskViewModel::class.java]
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_add, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean = when (item.itemId) {
        R.id.action_save -> {
            //TODO 12 : Create AddTaskViewModel and insert new task to database
            val etTitle = findViewById<EditText>(R.id.add_ed_title)
            val etDescription = findViewById<EditText>(R.id.add_ed_description)

            val title = etTitle.text.toString()
            val description = etDescription.text.toString()

            if (title.isEmpty() || description.isEmpty()) {
                Toast.makeText(this, getText(R.string.empty_task_message), Toast.LENGTH_SHORT)
                    .show()
            } else {
                val newTask = Task(
                    title = title,
                    description = description,
                    dueDateMillis = dueDateMillis
                )
                addTaskViewModel.addTask(newTask)
                onBackPressedDispatcher.onBackPressed()
            }
            true
        }

        else -> super.onOptionsItemSelected(item)
    }


    fun showDatePicker(view: View) {
        DatePickerFragment().show(supportFragmentManager, TAG_DATE_PICKER)
    }

    override fun onDialogDateSet(tag: String?, year: Int, month: Int, dayOfMonth: Int) {
        val calendar = Calendar.getInstance()
        calendar.set(year, month, dayOfMonth)
        val dateFormat = SimpleDateFormat(PATTERN_DATE, Locale.getDefault())
        findViewById<TextView>(R.id.add_tv_due_date).text = dateFormat.format(calendar.time)

        dueDateMillis = calendar.timeInMillis
    }

    companion object {
        const val TAG_DATE_PICKER = "datePicker"
    }
}