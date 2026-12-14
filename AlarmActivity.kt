package com.mts.smartmissionalarm

import android.app.Activity
import android.content.Intent
import android.media.Ringtone
import android.media.RingtoneManager
import android.os.Bundle
import android.view.WindowManager
import android.widget.*

class AlarmActivity : Activity() {
    private var ringtone: Ringtone? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        window.addFlags(WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED or WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON)
        ringtone = RingtoneManager.getRingtone(this, RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM))
        ringtone?.play()

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 70, 28, 28)
        }
        layout.addView(TextView(this).apply {
            text = "WAKE UP. YOUR MISSION IS READY."
            textSize = 24f
        })
        layout.addView(TextView(this).apply {
            text = "Complete the challenge to stop this alarm."
            textSize = 17f
            setPadding(0, 16, 0, 28)
        })
        layout.addView(Button(this).apply {
            text = "START RANDOM MISSION"
            setOnClickListener { startActivity(Intent(this@AlarmActivity, MissionActivity::class.java)) }
        })
        setContentView(layout)
    }

    override fun onDestroy() {
        ringtone?.stop()
        super.onDestroy()
    }
}
