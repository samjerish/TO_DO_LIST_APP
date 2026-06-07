package com.example.myapplication

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class TodoViewModel : ViewModel() {
    private val _todoList = mutableStateListOf<TodoItem>()
    val todoList: List<TodoItem> get() = _todoList

    private val _deletedList = mutableStateListOf<TodoItem>()
    val deletedList: List<TodoItem> get() = _deletedList

    fun addTodo(task: String, hour: Int, minute: Int) {
        if (task.isNotBlank()) {
            _todoList.add(TodoItem(task = task, targetHour = hour, targetMinute = minute))
        }
    }

    fun removeTodo(item: TodoItem) {
        if (_todoList.remove(item)) {
            _deletedList.add(item)
        }
    }

    fun restoreTodo(item: TodoItem) {
        if (_deletedList.remove(item)) {
            _todoList.add(item)
        }
    }
    
    // For the snackbar undo if needed (backwards compatibility or direct re-add)
    fun reAddTodo(item: TodoItem) {
        if (_deletedList.contains(item)) {
            restoreTodo(item)
        } else if (!_todoList.contains(item)) {
            _todoList.add(item)
        }
    }

    fun permanentlyDeleteTodo(item: TodoItem) {
        _deletedList.remove(item)
    }

    fun toggleTodo(item: TodoItem) {
        val index = _todoList.indexOf(item)
        if (index != -1) {
            _todoList[index] = item.copy(isDone = !item.isDone)
        }
    }

    fun editTodo(item: TodoItem, newTask: String, hour: Int, minute: Int) {
        val index = _todoList.indexOf(item)
        if (index != -1 && newTask.isNotBlank()) {
            _todoList[index] = item.copy(task = newTask, targetHour = hour, targetMinute = minute)
        }
    }
}
