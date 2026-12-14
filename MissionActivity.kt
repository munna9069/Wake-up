package com.mts.smartmissionalarm

import android.app.Activity
import android.os.Bundle
import android.widget.*
import kotlin.random.Random

class MissionActivity : Activity() {
    private val missions = listOf("Push-up", "Squat", "Wash face", "Math puzzle", "Walking", "Memory game", "QR scan in bathroom")
    private var answer = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val mission = missions.random()
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 48, 24, 24)
        }
        layout.addView(TextView(this).apply {
            text = "TODAY'S RANDOM MISSION"
            textSize = 23f
        })
        layout.addView(TextView(this).apply {
            text = mission
            textSize = 30f
            setPadding(0, 24, 0, 20)
        })
        when (mission) {
            "Math puzzle" -> mathMission(layout)
            "Memory game" -> memoryMission(layout)
            "Walking" -> simpleMission(layout, "Walk around for 1 minute, then confirm.")
            "Wash face" -> simpleMission(layout, "Go wash your face. For this prototype, tap confirm when finished.")
            "QR scan in bathroom" -> simpleMission(layout, "QR scanning will be added in the next build. For now, use the confirmation step.")
            "Push-up" -> simpleMission(layout, "Complete 4 push-ups. Camera-based rep counting is planned for the next build.")
            else -> simpleMission(layout, "Complete 5 squats. Camera-based rep counting is planned for the next build.")
        }
        setContentView(layout)
    }

    private fun mathMission(layout: LinearLayout) {
        val a = Random.nextInt(7, 20); val b = Random.nextInt(2, 9); answer = a + b
        layout.addView(TextView(this).apply { text = "Solve: $a + $b = ?" ; textSize = 22f })
        val input = EditText(this).apply { hint = "Your answer"; inputType = 2 }
        layout.addView(input)
        layout.addView(Button(this).apply {
            text = "CHECK ANSWER"
            setOnClickListener {
                if (input.text.toString().toIntOrNull() == answer) finishMission()
                else Toast.makeText(this@MissionActivity, "Not quite. Try again!", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun memoryMission(layout: LinearLayout) {
        val sequence = (1..4).map { Random.nextInt(1, 10) }
        layout.addView(TextView(this).apply {
            text = "Remember this sequence: ${sequence.joinToString("  ")}"
            textSize = 21f
        })
        val input = EditText(this).apply { hint = "Type the 4 digits"; inputType = 2 }
        layout.addView(input)
        layout.addView(Button(this).apply {
            text = "CHECK MEMORY"
            setOnClickListener {
                if (input.text.toString() == sequence.joinToString("")) finishMission()
                else Toast.makeText(this@MissionActivity, "Try again.", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun simpleMission(layout: LinearLayout, instruction: String) {
        layout.addView(TextView(this).apply { text = instruction; textSize = 18f })
        layout.addView(Button(this).apply {
            text = "MISSION COMPLETE"
            setOnClickListener { finishMission() }
        })
    }

    private fun finishMission() {
        Toast.makeText(this, "Mission complete. Alarm dismissed!", Toast.LENGTH_SHORT).show()
        finishAffinity()
    }
}
