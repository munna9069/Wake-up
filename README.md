# Smart Mission Alarm — prototype 0.1

This is a starter Android Studio project for the requested Smart Mission Alarm.

## Current prototype
- Daily alarm scheduling using Android AlarmManager.
- Full-screen alarm activity when launched by the alarm receiver.
- Random selection from the seven requested mission types.
- Working Math Puzzle and Memory Game verification.
- Starter confirmation screens for push-up, squat, wash-face, walking and QR missions.

## Important limitations in this first prototype
- Push-up and squat are not yet verified by camera pose detection; they currently use a confirmation screen.
- Walking is not yet verified by the step-counter sensor.
- Wash-face and bathroom QR missions are not yet verified; QR camera scanning is a planned next step.
- The alarm currently uses the device's default alarm tone.
- Android manufacturers may restrict background launches or alarms with battery optimization. Grant exact-alarm and notification permissions, and exempt the app from battery optimization if your phone requires it.
- A force stop, reboot behavior, permission denial, or device-specific background restrictions can prevent alarms. Do not rely on this prototype for safety-critical reminders.

## Build
1. Install Android Studio on a computer.
2. Open this folder as an existing project.
3. Let Gradle sync and install the Android SDK requested by Android Studio.
4. Connect an Android phone with USB debugging enabled, or use an emulator.
5. Press Run. To create an APK, use Build > Build Bundle(s) / APK(s) > Build APK(s).

Package: `com.mts.smartmissionalarm`
Min Android version: Android 8.0 (API 26)

## Next development milestones
1. Add persistent alarm audio foreground service and reliable reboot rescheduling.
2. Add CameraX + on-device pose detection for push-up and squat rep counting.
3. Add step-counter verification for walking.
4. Add QR code generation/scanning for bathroom verification.
5. Add custom sounds, themes, repeat days, multiple alarms, snooze policy and settings.
