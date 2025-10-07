package com.dicoding.todoapp.ui.list

import android.content.Context
import android.graphics.Paint
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatTextView
import androidx.core.content.ContextCompat
import com.dicoding.todoapp.R
import com.dicoding.todoapp.utils.ZERO

class TaskTitleView : AppCompatTextView {
    private var mState = ZERO

    constructor(context: Context, attrs: AttributeSet, defStyleAttr: Int) : super(
        context,
        attrs,
        defStyleAttr
    )

    constructor(context: Context, attrs: AttributeSet) : super(context, attrs)
    constructor(context: Context) : super(context)

    var state: Int
        get() = mState
        set(state) {
            when (state) {
                DONE -> {
                    paintFlags = Paint.STRIKE_THRU_TEXT_FLAG
                    setTextColor(ContextCompat.getColor(context, R.color.black))
                }
                NORMAL -> {
                    paintFlags = ZERO
                    setTextColor(ContextCompat.getColor(context, R.color.black))
                }
                OVERDUE -> {
                    paintFlags = ZERO
                    setTextColor(ContextCompat.getColor(context, android.R.color.holo_red_dark))
                }
                else -> return
            }
            mState = state
        }

    companion object {
        const val NORMAL = 0
        const val DONE = 1
        const val OVERDUE = 2
    }
}