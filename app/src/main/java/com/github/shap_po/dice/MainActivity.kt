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
            for (i in 0..8) {
                val value = if (i < rolls.size) rolls[i] else 0
                setDie(i, value)
            }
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

    private fun setDie(index: Int, value: Int) {
        val dieImageView = when (index) {
            0 -> binding.ivDice0
            1 -> binding.ivDice1
            2 -> binding.ivDice2
            3 -> binding.ivDice3
            4 -> binding.ivDice4
            5 -> binding.ivDice5
            6 -> binding.ivDice6
            7 -> binding.ivDice7
            8 -> binding.ivDice8
            else -> null
        } ?: return

        if (value == 0) {
            dieImageView.visibility = android.view.View.GONE
            return
        }
        dieImageView.visibility = android.view.View.VISIBLE

        val drawableRes = when (value) {
            1 -> R.drawable.dice_1
            2 -> R.drawable.dice_2
            3 -> R.drawable.dice_3
            4 -> R.drawable.dice_4
            5 -> R.drawable.dice_5
            6 -> R.drawable.dice_6
            else -> null
        } ?: return

        dieImageView.setImageResource(drawableRes)
    }
}