package ro.pub.cs.systems.eim.practicaltest01var07

import android.app.Service
import android.content.Intent
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import kotlin.random.Random

class PracticalTest01Var07Service : Service() {

    private val handler = Handler(Looper.getMainLooper())
    private val tick = object : Runnable {
        override fun run() {
            broadcastRandoms()
            handler.postDelayed(this, 10_000L) // la 10 secunde
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        handler.removeCallbacks(tick)
        handler.post(tick)
        return START_STICKY
    }

    override fun onDestroy() {
        android.util.Log.d("SERVICE", "Service stopped")
        handler.removeCallbacks(tick)
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    private fun broadcastRandoms() {
        val i = Intent(ACTION_RANDOM_VALUES)
            .putExtra(EXTRA_V1, Random.nextInt(0, 11))
            .putExtra(EXTRA_V2, Random.nextInt(0, 11))
            .putExtra(EXTRA_V3, Random.nextInt(0, 11))
            .putExtra(EXTRA_V4, Random.nextInt(0, 11))
        sendBroadcast(i)
    }

    companion object {
        const val ACTION_RANDOM_VALUES =
            "ro.pub.cs.systems.eim.practicaltest01var07.RANDOM_VALUES"
        const val EXTRA_V1 = "v1"
        const val EXTRA_V2 = "v2"
        const val EXTRA_V3 = "v3"
        const val EXTRA_V4 = "v4"
    }
}
