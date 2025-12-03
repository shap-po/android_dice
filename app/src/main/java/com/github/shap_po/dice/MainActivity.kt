package com.github.shap_po.dice

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.github.shap_po.dice.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    val viewModel by viewModels<MainViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel.rolls.observe(this) { rolls ->
            binding.textRolls.text = rolls.joinToString(", ")
        }
        binding.buttonRoll.setOnClickListener {
            val diceCountStr = binding.inputDiceCount.text.toString()
            val diceCount = if (diceCountStr.isEmpty()) 1 else diceCountStr.toInt()
            
            viewModel.rollDice(diceCount)
        }
    }
}