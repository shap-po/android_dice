package com.github.shap_po.dice

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {
    private val _rolls = MutableLiveData(listOf(1))
    val rolls: LiveData<List<Int>>
        get() = _rolls

    fun rollDice(count: Int) {
        val newRolls = List(count) { (1..6).random() }
        _rolls.value = newRolls
    }
}