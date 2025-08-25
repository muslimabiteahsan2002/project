package com.muslima.myapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import com.muslima.myapp.databinding.ActivityMainBinding
import java.lang.Math.*
import kotlin.RuntimeException
import kotlin.math.cos
import kotlin.math.ln
import kotlin.math.log10
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt
import kotlin.math.tan

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var tvResult: TextView
    private lateinit var tvMain: TextView
    private lateinit var bac: Button
    private lateinit var bc: Button
    private lateinit var bOpen: Button
    private lateinit var bClose: Button
    private lateinit var bSin: Button
    private lateinit var bCos: Button
    private lateinit var bTan: Button
    private lateinit var blog: Button
    private lateinit var bln: Button
    private lateinit var bFact: Button
    private lateinit var bSquare: Button
    private lateinit var bSqrt: Button
    private lateinit var bInv: Button
    private lateinit var num0: Button
    private lateinit var num1: Button
    private lateinit var num2: Button
    private lateinit var num3: Button
    private lateinit var num4: Button
    private lateinit var num5: Button
    private lateinit var num6: Button
    private lateinit var num7: Button
    private lateinit var num8: Button
    private lateinit var num9: Button
    private lateinit var bpi: Button
    private lateinit var bMul: Button
    private lateinit var bMinus: Button
    private lateinit var bPlus: Button
    private lateinit var bEqual: Button
    private lateinit var bDot: Button
    private lateinit var bDiv: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        tvMain = binding.mainTv
        tvResult = binding.resultTv
        bac = binding.bac
        bc = binding.bc
        bln = binding.bln
        blog = binding.blog
        bOpen = binding.bopen
        bClose = binding.bclose
        bSin = binding.bsin
        bCos = binding.bcos
        bTan = binding.btan
        bFact = binding.bfact
        bSquare = binding.bsquare
        bSqrt = binding.broot
        num0 = binding.b0
        num1 = binding.b1
        num2 = binding.b2
        num3 = binding.b3
        num4 = binding.b4
        num5 = binding.b5
        num6 = binding.b6
        num7 = binding.b7
        num8 = binding.b8
        num9 = binding.b9
        bInv = binding.binv
        bpi = binding.bpi
        bMul = binding.bmul
        bMinus = binding.bminus
        bPlus = binding.badd
        bDot = binding.bpoint
        bDiv = binding.bdev
        bEqual = binding.bequal
        binding.boff.setOnClickListener {
            tvMain.visibility= View.GONE
            tvResult.visibility=View.GONE
        }
        bOpen.setOnClickListener {
            tvMain.visibility= View.VISIBLE
            tvResult.visibility=View.VISIBLE
            setAllButton()
        }
    }

    private fun setAllButton() {
        num0.setOnClickListener { setOp("0") }
        num1.setOnClickListener { setOp("1") }
        num2.setOnClickListener { setOp("2") }
        num3.setOnClickListener { setOp("3") }
        num4.setOnClickListener { setOp("4") }
        num5.setOnClickListener { setOp("5") }
        num6.setOnClickListener { setOp("6") }
        num7.setOnClickListener { setOp("7") }
        num8.setOnClickListener { setOp("8") }
        num9.setOnClickListener { setOp("9") }
        bDot.setOnClickListener { setOp(".") }
        bOpen.setOnClickListener { setOp("(") }
        bClose.setOnClickListener {

            val str = tvMain.text.toString()
            if (!str.get(index = str.length - 1).equals("/")) {
                setOp("/")
            }
        }
        bPlus.setOnClickListener {
            val str = tvMain.text.toString()
            if (!str.get(index = str.length - 1).equals("+")) {
                setOp("+")
            }
        }
        bDiv.setOnClickListener { setOp("/") }
        blog.setOnClickListener { setOp("log") }
        bln.setOnClickListener { setOp("ln") }
        bSin.setOnClickListener { setOp("sin") }
        bCos.setOnClickListener { setOp("cos") }
        bTan.setOnClickListener { setOp("tan") }
        bpi.setOnClickListener {
            setOp("3.142")
            tvResult.text = bpi.text.toString()
        }
        bMinus.setOnClickListener {
            val str = tvMain.text.toString()
            if (!str.get(index = str.length - 1).equals("-")) {
                setOp("+")
            }
        }
        bMul.setOnClickListener {
            val str = tvMain.text.toString()
            if (!str.get(index = str.length - 1).equals("*")) {
                setOp("*")
            }
        }
        bSqrt.setOnClickListener {
            if (tvMain.text.toString().isEmpty()) {
                Toast.makeText(this, "Please,Enter a  valid number", Toast.LENGTH_LONG).show()
            } else {
                val str = tvMain.text.toString()
                val r = sqrt(str.toDouble())
                val result = r.toString()
                tvMain.text = result
            }
        }
        bac.setOnClickListener {
            tvMain.text = ""
            tvResult.text = ""
        }
        bc.setOnClickListener {
            var str = tvMain.text.toString()
            if (str != "") {
                str = str.substring(0, str.length - 1)
                tvMain.text = str
            }
        }
        bSquare.setOnClickListener {
            if (tvMain.text.toString().isEmpty()) {
                Toast.makeText(this, "Please, enter a valid number", Toast.LENGTH_LONG).show()
            } else {
                val n = tvMain.text.toString().toDouble()
                val square = n * n
                tvMain.text = square.toString()
                tvResult.text = "$n²"
            }
        }
        bFact.setOnClickListener {
            if (tvMain.text.toString().isEmpty()) {
                Toast.makeText(this, "Please, enter a valid number", Toast.LENGTH_LONG).show()
            } else {
                val n = tvMain.text.toString().toInt()
                val fact = factorial(n)
                tvMain.text = fact.toString()
                tvResult.text = "$n!"
            }
        }
        bEqual.setOnClickListener {
            val str = tvMain.text.toString()
            val resul = equalButton(str)
            val r = resul.toString()
            tvMain.text = r
            tvResult.text = str
        }
    }

    private fun equalButton(str: String): Double {
        return object : Any() {
            var pos = -1
            var ch = 0
            fun nextChar() {
                ch = if (++pos < str.length) str[pos].toInt() else -1
            }

            fun eat(charToEat: Int): Boolean {
                while (ch == ' '.toInt()) nextChar()
                if (ch == charToEat) {
                    nextChar()
                    return true
                }
                return false
            }

            fun parse(): Double {
                nextChar()
                val x = parseExpression()
                if (pos < str.length) throw RuntimeException("Unexpected: " + ch.toChar())
                return x
            }

            private fun parseExpression(): Double {
                var x = parseTerm()
                while (true) {
                    if (eat('+'.toInt())) x += parseTerm() //*addition
                    else if (eat('-'.toInt())) x -= parseTerm() //minus
                    else return x
                }
            }

            fun parseTerm(): Double {
                var x = parseFactor()
                while (true) {
                    if (eat('*'.toInt())) x *= parseFactor()
                    else if (eat('/'.toInt())) x /= parseFactor()
                    else return x
                }
            }

            fun parseFactor(): Double {
                if (eat('+'.toInt())) return parseFactor()
                if (eat('-'.toInt())) return -parseFactor()
                var x: Double
                val startPos = pos
                if (eat('('.toInt())){
                    x=parseExpression()
                    eat(')'.toInt())
                }else if(ch>='0'.toInt() && ch<='9'.toInt() || ch=='.'.toInt()){
                    while (ch>='0'.toInt() && ch<='9'.toInt() || ch=='.'.toInt()) nextChar()
                    x=str.substring(startPos,pos).toDouble()
                }else if (ch >= 'a'.toInt() && ch <= 'z'.toInt()) {
                    // on below function we are checking for the operator in our expression.
                    while (ch >= 'a'.toInt() && ch <= 'z'.toInt()) nextChar()
                    val func = str.substring(startPos, pos)
                    // calling a method to parse our factor.
                    x = parseFactor()
                    // on below line we are checking for square root.
                    x = when (func) {
                            "sqrt" -> {
                                sqrt(x)
                            }
                            "sin" -> {
                                sin(toRadians(x))
                            }
                            "cos" -> {
                                cos(toRadians(x))
                            }
                            "tan" -> {
                                tan(toRadians(x))
                            }
                            "log" -> {
                                log10(x)
                            }
                            "ln" -> {
                                ln(x)
                            }
                            else -> {
                                throw RuntimeException("Unknown function: $func")
                            }
                        }
                }else{
                    throw RuntimeException("UN"+ch.toChar())
                }
                if (eat('^'.toInt()))x= x.pow(parseFactor())
                return x
            }
        }.parse()
    }

    private fun factorial(n: Int): Int {
        return if (n == 0 || n == 1) 1 else n * factorial(n - 1)
    }

    private fun setOp(op: String) {
        tvMain.text = "${tvMain.text}$op"
    }
}