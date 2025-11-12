package ro.pub.cs.systems.eim.practicaltest01var07

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import kotlin.random.Random

class PracticalTest01Var07MainActivity : ComponentActivity() {

    private var lastResult: Double? = null

    companion object {
        private const val KEY_LAST_RESULT = "last_result"
        private const val TAG = "PracticalTest01Var07"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_practical_test01_var07_main)

        val et1 = findViewById<EditText>(R.id.et1)
        val et2 = findViewById<EditText>(R.id.et2)
        val et3 = findViewById<EditText>(R.id.et3)
        val et4 = findViewById<EditText>(R.id.et4)
        val btnRandom = findViewById<Button>(R.id.btnRandom)
        val btnSet = findViewById<Button>(R.id.btnSet)

        if (savedInstanceState != null && savedInstanceState.containsKey(KEY_LAST_RESULT)) {
            lastResult = savedInstanceState.getDouble(KEY_LAST_RESULT)
            Log.d(TAG, "Restored lastResult = $lastResult")
            Toast.makeText(this, "Restored: $lastResult", Toast.LENGTH_SHORT).show()
        }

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
        ) { res ->
            if (res.resultCode == Activity.RESULT_OK) {
                val value = res.data?.getDoubleExtra("result", 0.0) ?: 0.0

                lastResult = value
                Toast.makeText(this, "Result: $value", Toast.LENGTH_LONG).show()
                Log.d(TAG, "Received result = $value")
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

        startService(Intent(this, PracticalTest01Var07Service::class.java))
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        lastResult?.let { outState.putDouble(KEY_LAST_RESULT, it) }
        Log.d(TAG, "Saved lastResult = $lastResult")
    }

    override fun onDestroy() {
        stopService(Intent(this, PracticalTest01Var07Service::class.java))
        super.onDestroy()
    }
}
