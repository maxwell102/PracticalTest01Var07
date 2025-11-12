package ro.pub.cs.systems.eim.practicaltest01var07

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import kotlin.random.Random

class PracticalTest01Var07MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_practical_test01_var07_main)

        val et1 = findViewById<EditText>(R.id.et1)
        val et2 = findViewById<EditText>(R.id.et2)
        val et3 = findViewById<EditText>(R.id.et3)
        val et4 = findViewById<EditText>(R.id.et4)
        val btnRandom = findViewById<Button>(R.id.btnRandom)
        val btnSet = findViewById<Button>(R.id.btnSet)

        btnRandom.setOnClickListener {
            listOf(et1, et2, et3, et4).forEach { field ->
                val v = field.text.toString().toDoubleOrNull()
                if (v == null) {
                    val rnd = Random.nextDouble(0.0, 10.0)
                    field.setText(String.format("%.2f", rnd))
                }
            }
        }

        val launcher = registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val value = result.data?.getDoubleExtra("result", 0.0) ?: 0.0
                Toast.makeText(this, "Result: $value", Toast.LENGTH_LONG).show()
            }
        }

        btnSet.setOnClickListener {
            val i = Intent(this, PracticalTest01Var07SecondaryActivity::class.java)
                .putExtra("val1", et1.text.toString())
                .putExtra("val2", et2.text.toString())
                .putExtra("val3", et3.text.toString())
                .putExtra("val4", et4.text.toString())
            launcher.launch(i)
        }
    }
}
