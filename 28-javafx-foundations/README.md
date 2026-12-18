# Focus Planner

Focus Planner is a small JavaFX desktop app for setting up one intentional work block. A user names a task, selects an energy level, and chooses a duration; saving the session updates a preview panel and readiness bar.

## Compile and run

This project uses OpenJFX 11 modules. Set `JAVAFX_LIB` to the directory containing the OpenJFX JAR files, then run these commands from this folder in PowerShell:

```powershell
javac --module-path $env:JAVAFX_LIB --add-modules javafx.controls -d out (Get-ChildItem src -Filter *.java | ForEach-Object { $_.FullName })
java --module-path $env:JAVAFX_LIB --add-modules javafx.controls -cp out FocusPlannerApp
```

## Design notes

- `FocusPlannerApp` owns the scene graph: a `BorderPane` divides the title, input form, and preview. The form demonstrates common controls, layout panes, styling, and event handlers without mixing persistence into the UI.
- `FocusSession` is a separate model object. It validates its own state and calculates the readiness value, which lets the presentation change without moving business rules into button handlers.
- This version deliberately keeps one in-memory session. A later version could add a list of sessions or file persistence, but those features would distract from the scene-graph and layout fundamentals here.
