package ro.pub.cs.systems.eim.practicaltest01var07

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.ComponentActivity
import kotlin.math.round

class PracticalTest01Var07SecondaryActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_practical_test01_var07_secondary)

        val et1 = findViewById<EditText>(R.id.et1)
        val et2 = findViewById<EditText>(R.id.et2)
        val et3 = findViewById<EditText>(R.id.et3)
        val et4 = findViewById<EditText>(R.id.et4)
        val btnSum = findViewById<Button>(R.id.btnSum)
        val btnProduct = findViewById<Button>(R.id.btnProduct)

        val i = intent
        et1.setText(i.getStringExtra("val1"))
        et2.setText(i.getStringExtra("val2"))
        et3.setText(i.getStringExtra("val3"))
        et4.setText(i.getStringExtra("val4"))

        fun sendResult(value: Double) {
            val r = Intent().putExtra("result", value)
            setResult(Activity.RESULT_OK, r)
            finish()
        }

        btnSum.setOnClickListener {
            val vals = listOf(et1, et2, et3, et4).map { it.text.toString().toDoubleOrNull() ?: 0.0 }
            sendResult(round(vals.sum() * 100) / 100)
        }

        btnProduct.setOnClickListener {
            val vals = listOf(et1, et2, et3, et4).map { it.text.toString().toDoubleOrNull() ?: 1.0 }
            sendResult(round(vals.reduce { a, b -> a * b } * 100) / 100)
        }
    }
}
