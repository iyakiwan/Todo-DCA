package com.dicoding.todoapp.ui.detail

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.dicoding.todoapp.R
import com.dicoding.todoapp.data.Task
import com.dicoding.todoapp.ui.ViewModelFactory
import com.dicoding.todoapp.utils.DateConverter
import com.dicoding.todoapp.utils.TASK_ID
import com.dicoding.todoapp.utils.ZERO

class DetailTaskActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task_detail)

        //TODO 11 : Show detail task and implement delete action
        val detailTaskViewModel: DetailTaskViewModel

        val taskId = intent.getIntExtra(TASK_ID, ZERO)

        val factory = ViewModelFactory.getInstance(this)
        detailTaskViewModel = ViewModelProvider(this, factory)[DetailTaskViewModel::class.java]

        detailTaskViewModel.setTaskId(taskId)

        detailTaskViewModel.task.observe(this, Observer(this::showDetailView))

        val button = findViewById<Button>(R.id.btn_delete_task)

        button.setOnClickListener {
            detailTaskViewModel.deleteTask()

            onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun showDetailView(task: Task?) {
        val title: TextView = findViewById(R.id.detail_ed_title)
        val description :TextView  = findViewById(R.id.detail_ed_description)
        val date : TextView = findViewById(R.id.detail_ed_due_date)

        task?.let {
            title.text = it.title
            description.text = it.description
            date.text = DateConverter.convertMillisToString(it.dueDateMillis)
        }
    }
}