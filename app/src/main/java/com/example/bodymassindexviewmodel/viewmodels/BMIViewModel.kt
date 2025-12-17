package com.example.bodymassindexviewmodel.viewmodels

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class BMIViewModel: ViewModel() {
    private val _height = mutableStateOf("")
    private val _weight = mutableStateOf("")

    val height: String
        get() = _height.value

    val weight: String
        get() = _weight.value

    val bmi: Float
        get() {
            val h = _height.value.toFloatOrNull() ?: return 0.0f
            val w = _weight.value.toFloatOrNull() ?: return 0.0f

            val heightToMeters = h / 100

            return w / (heightToMeters * heightToMeters)
        }

    fun heightInput(newValue: String) {
        _height.value = newValue
    }

    fun weightInput(newValue: String) {
        _weight.value = newValue
    }

}