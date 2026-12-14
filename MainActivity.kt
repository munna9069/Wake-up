package com.mts.smartmissionalarm

import android.app.*
import android.content.*
import android.os.Bundle
import android.provider.Settings
import android.widget.*
import java.util.Calendar

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val pad = 24
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(pad, 40, pad, pad)
        }
        layout.addView(TextView(this).apply {
            text = "SMART MISSION ALARM"
            textSize = 25f
        })
        layout.addView(TextView(this).apply {
            text = "One mission. No easy snooze. Wake up and move."
            textSize = 15f
            setPadding(0, 10, 0, 24)
        })
        val time = TimePicker(this).apply { setIs24HourView(true) }
        layout.addView(time)
        val save = Button(this).apply { text = "SET ALARM" }
        layout.addView(save)
        val info = TextView(this).apply {
            text = "Random mission pool: Push-up, Squat, Wash face, Math, Walking, Memory, QR."
            setPadding(0, 22, 0, 0)
        }
        layout.addView(info)
        save.setOnClickListener {
            if (android.os.Build.VERSION.SDK_INT >= 31 &&
                !getSystemService(AlarmManager::class.java).canScheduleExactAlarms()) {
                startActivity(Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM))
                Toast.makeText(this, "Allow exact alarms, then set it again.", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            val cal = Calendar.getInstance().apply {
                set(Calendar.HOUR_OF_DAY, time.hour)
                set(Calendar.MINUTE, time.minute)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
                if (before(Calendar.getInstance())) add(Calendar.DAY_OF_YEAR, 1)
            }
            val intent = Intent(this, AlarmReceiver::class.java)
            val pi = PendingIntent.getBroadcast(
                this, 1001, intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            val am = getSystemService(AlarmManager::class.java)
            am.setAlarmClock(AlarmManager.AlarmClockInfo(cal.timeInMillis, pi), pi)
            Toast.makeText(this, "Alarm scheduled for ${time.hour}:${time.minute.toString().padStart(2,'0')}", Toast.LENGTH_LONG).show()
        }
        setContentView(layout)
    }
}
