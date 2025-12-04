package com.github.shap_po.dice

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.github.shap_po.dice.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private val binding by lazy { ActivityMainBinding.inflate(layoutInflater) }
    val viewModel by viewModels<MainViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        viewModel.rolls.observe(this) { rolls ->
            binding.textRolls.text = rolls.joinToString(", ")
        }
        viewModel.rolling.observe(this) { rolling ->
            binding.buttonRoll.text = if (rolling) "Stop" else "Roll"
            binding.inputDiceCount.isEnabled = !rolling
        }
        binding.buttonRoll.setOnClickListener {
            if (viewModel.rolling.value == true) {
                viewModel.stopRolling()
                return@setOnClickListener
            }

            val diceCountStr = binding.inputDiceCount.text.toString()
            val diceCount = if (diceCountStr.isEmpty()) 1 else diceCountStr.toInt()

            viewModel.rollDice(diceCount)
        }
    }
}