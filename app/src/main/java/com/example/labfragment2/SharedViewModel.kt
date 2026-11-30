package com.example.labfragment2

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class SharedViewModel : ViewModel() {
    // Private: only this class can change the value
    private val _selected = MutableLiveData<String>()
    // Public: Fragments can only observe it (read-only)
    val selected: LiveData<String> = _selected
    fun select(item: String) {
        _selected.value = item
    }
}