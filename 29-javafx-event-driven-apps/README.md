# Study Sprint

Study Sprint is a small JavaFX desktop app that turns a study goal into a short, trackable work session. Enter a topic, choose a duration, start the sprint, then use the button to record focused five-minute blocks. The progress display and status message change immediately after each event.

## Compile and run

This project uses OpenJFX 11 modules. Set `JAVAFX_LIB` to the folder containing the OpenJFX JAR files, then run these PowerShell commands from this folder:

```powershell
javac --module-path $env:JAVAFX_LIB --add-modules javafx.controls -d out (Get-ChildItem src -Filter *.java | ForEach-Object { $_.FullName })
java --module-path $env:JAVAFX_LIB --add-modules javafx.controls -cp out StudySprintApp
```

## Design notes

- `StudySprintApp` owns the controls and event handlers. Lambdas update the labels, buttons, and progress bar in response to user actions, which keeps the event flow visible in one place.
- `StudySprint` is a separate state model. It validates its construction, caps progress at the chosen duration, and exposes only the operations the UI needs.
- The app intentionally measures progress in five-minute blocks instead of adding a timer. That makes the event-driven state changes clear while avoiding background-thread and timer complexity in this focused exercise.
