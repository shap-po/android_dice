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
            binding.tvRolls.text = rolls.joinToString(", ")
        }
        viewModel.rolling.observe(this) { rolling ->
            binding.btnRoll.setText(if (rolling) R.string.stop_roll else R.string.roll)
            binding.etDiceCount.isEnabled = !rolling
        }
        binding.btnRoll.setOnClickListener {
            if (viewModel.rolling.value == true) {
                viewModel.stopRolling()
                return@setOnClickListener
            }

            val diceCountStr = binding.etDiceCount.text.toString()
            val diceCount = if (diceCountStr.isEmpty()) 1 else diceCountStr.toInt()

            viewModel.rollDice(diceCount)
        }
    }
}