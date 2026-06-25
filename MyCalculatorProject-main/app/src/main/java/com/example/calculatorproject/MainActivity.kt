package com.example.calculatorproject

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.calculatorproject.databinding.ActivityMainBinding
import android.view.View
import kotlin.math.*

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private var currentInput = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        numberListeners()
        operatorListeners()
        scientificListeners()
    }

    private fun numberListeners() {

        binding.btn0.setOnClickListener { append("0") }
        binding.btn1.setOnClickListener { append("1") }
        binding.btn2.setOnClickListener { append("2") }
        binding.btn3.setOnClickListener { append("3") }
        binding.btn4.setOnClickListener { append("4") }
        binding.btn5.setOnClickListener { append("5") }
        binding.btn6.setOnClickListener { append("6") }
        binding.btn7.setOnClickListener { append("7") }
        binding.btn8.setOnClickListener { append("8") }
        binding.btn9.setOnClickListener { append("9") }

        binding.btnDot.setOnClickListener {
            append(".")
        }
    }

    private fun operatorListeners() {

        binding.btnPlus.setOnClickListener {
            append("+")
        }

        binding.btnMinus.setOnClickListener {
            append("-")
        }

        binding.btnMultiply.setOnClickListener {
            append("*")
        }

        binding.btnDivide.setOnClickListener {
            append("/")
        }

        binding.btnPercent.setOnClickListener {
            append("%")
        }

        binding.btnAC.setOnClickListener {
            currentInput = ""
            binding.tvDisplay.text = "0"
        }

        binding.btnBack.setOnClickListener {

            if (currentInput.isNotEmpty()) {

                currentInput =
                    currentInput.substring(
                        0,
                        currentInput.length - 1
                    )

                binding.tvDisplay.text =
                    if (currentInput.isEmpty())
                        "0"
                    else
                        currentInput
            }
        }

        binding.btnEqual.setOnClickListener {

            try {

                val result =
                    evaluateExpression(currentInput)

                binding.tvDisplay.text =
                    result.toString()

                currentInput =
                    result.toString()

            } catch (e: Exception) {

                binding.tvDisplay.text =
                    "Error"
            }
        }
    }

    private fun append(value: String) {

        currentInput += value
        binding.tvDisplay.text = currentInput
    }

    private fun evaluateExpression(expression: String): Double {

        val clean =
            expression.replace("%", "/100")

        return object {

            var pos = -1
            var ch = 0

            fun nextChar() {
                ch =
                    if (++pos < clean.length)
                        clean[pos].code
                    else
                        -1
            }

            fun eat(charToEat: Int): Boolean {

                while (ch == ' '.code)
                    nextChar()

                if (ch == charToEat) {

                    nextChar()
                    return true
                }

                return false
            }

            fun parse(): Double {

                nextChar()

                val x = parseExpression()

                if (pos < clean.length)
                    throw RuntimeException()

                return x
            }

            fun parseExpression(): Double {

                var x = parseTerm()

                while (true) {

                    x =
                        when {

                            eat('+'.code) ->
                                x + parseTerm()

                            eat('-'.code) ->
                                x - parseTerm()

                            else ->
                                return x
                        }
                }
            }

            fun parseTerm(): Double {

                var x = parseFactor()

                while (true) {

                    x =
                        when {

                            eat('*'.code) ->
                                x * parseFactor()

                            eat('/'.code) ->
                                x / parseFactor()

                            else ->
                                return x
                        }
                }
            }

            fun parseFactor(): Double {

                if (eat('+'.code))
                    return parseFactor()

                if (eat('-'.code))
                    return -parseFactor()

                val startPos = pos

                while (
                    ch in '0'.code..'9'.code ||
                    ch == '.'.code
                ) {
                    nextChar()
                }

                return clean
                    .substring(startPos, pos)
                    .toDouble()
            }

        }.parse()
    }
    private fun scientificListeners() {

        binding.btnScientific.setOnClickListener {

            if (binding.scientificPanel.visibility == View.GONE) {

                binding.scientificPanel.visibility = View.VISIBLE

                resizeButtons(20f)

            } else {

                binding.scientificPanel.visibility = View.GONE

                resizeButtons(24f)

            }
        }

        binding.btnPi.setOnClickListener {
            currentInput = Math.PI.toString()
            binding.tvDisplay.text = currentInput
        }

        binding.btnE.setOnClickListener {
            currentInput = Math.E.toString()
            binding.tvDisplay.text = currentInput
        }

        binding.btnSqrt.setOnClickListener {

            val value = currentInput.toDoubleOrNull()

            if (value != null) {

                currentInput = sqrt(value).toString()
                binding.tvDisplay.text = currentInput
            }
        }

        binding.btnSin.setOnClickListener {

            val value = currentInput.toDoubleOrNull()

            if (value != null) {

                currentInput =
                    sin(Math.toRadians(value)).toString()

                binding.tvDisplay.text = currentInput
            }
        }

        binding.btnCos.setOnClickListener {

            val value = currentInput.toDoubleOrNull()

            if (value != null) {

                currentInput =
                    cos(Math.toRadians(value)).toString()

                binding.tvDisplay.text = currentInput
            }
        }

        binding.btnTan.setOnClickListener {

            val value = currentInput.toDoubleOrNull()

            if (value != null) {

                currentInput =
                    tan(Math.toRadians(value)).toString()

                binding.tvDisplay.text = currentInput
            }
        }

        binding.btnLog.setOnClickListener {

            val value = currentInput.toDoubleOrNull()

            if (value != null && value > 0) {

                currentInput =
                    log10(value).toString()

                binding.tvDisplay.text = currentInput
            }
        }

        binding.btnLn.setOnClickListener {

            val value = currentInput.toDoubleOrNull()

            if (value != null && value > 0) {

                currentInput =
                    ln(value).toString()

                binding.tvDisplay.text = currentInput
            }
        }

        binding.btnFact.setOnClickListener {

            val value = currentInput.toIntOrNull()

            if (value != null && value >= 0) {

                currentInput =
                    factorial(value).toString()

                binding.tvDisplay.text = currentInput
            }
        }
    }
    private fun factorial(n: Int): Long {

        var result = 1L

        for (i in 1..n) {
            result *= i
        }

        return result
    }
    private fun resizeButtons(textSize: Float) {

        val buttons = listOf(

            binding.btn0,
            binding.btn1,
            binding.btn2,
            binding.btn3,
            binding.btn4,
            binding.btn5,
            binding.btn6,
            binding.btn7,
            binding.btn8,
            binding.btn9,

            binding.btnPlus,
            binding.btnMinus,
            binding.btnMultiply,
            binding.btnDivide,

            binding.btnEqual,
            binding.btnAC,
            binding.btnPercent,
            binding.btnBack,
            binding.btnDot
        )

        buttons.forEach {

            it.textSize = textSize

            val params = it.layoutParams
            params.height =
                if (binding.scientificPanel.visibility == View.VISIBLE)
                    150
                else
                    200

            it.layoutParams = params
        }
    }
}