package com.github.shap_po.dice

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    private val _rolls = MutableLiveData(listOf(1))
    val rolls: LiveData<List<Int>>
        get() = _rolls

    private val _rolling = MutableLiveData(false)
    val rolling: LiveData<Boolean>
        get() = _rolling

    private var job: Job? = null

    fun rollDice(count: Int) {
        job = viewModelScope.launch {
            _rolling.value = true
            repeat(10) {
                val newRolls = List(count) { (1..6).random() }
                _rolls.value = newRolls
                delay(50)
            }
            _rolling.value = false
        }
    }

    fun stopRolling() {
        job?.cancel()
        job = null
        _rolling.value = false
    }
}