import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/** A small JavaFX dashboard for preparing one focused work session. */
public final class FocusPlannerApp extends Application {
    private final FocusSession session = new FocusSession();

    private final Label taskSummary = new Label();
    private final Label durationSummary = new Label();
    private final Label status = new Label("Choose a task, then save the session.");
    private final ProgressBar readiness = new ProgressBar(0.0);

    @Override
    public void start(Stage stage) {
        TextField taskField = new TextField();
        taskField.setPromptText("Example: Review linked-list notes");

        ComboBox<String> energyBox = new ComboBox<>();
        energyBox.getItems().addAll("Low", "Steady", "High");
        energyBox.setValue("Steady");

        Slider minutesSlider = new Slider(15, 90, 30);
        minutesSlider.setShowTickLabels(true);
        minutesSlider.setShowTickMarks(true);
        minutesSlider.setMajorTickUnit(15);
        minutesSlider.setMinorTickCount(2);
        minutesSlider.setSnapToTicks(true);

        Label sliderValue = new Label("30 minutes");
        minutesSlider.valueProperty().addListener((observable, oldValue, newValue) ->
                sliderValue.setText(Math.round(newValue.doubleValue()) + " minutes"));

        Button saveButton = new Button("Save focus session");
        saveButton.setDefaultButton(true);
        saveButton.setOnAction(event -> saveSession(taskField, energyBox, minutesSlider));

        GridPane form = new GridPane();
        form.setHgap(12);
        form.setVgap(14);
        form.addRow(0, new Label("Task"), taskField);
        form.addRow(1, new Label("Energy"), energyBox);
        form.addRow(2, new Label("Duration"), minutesSlider);
        form.addRow(3, new Label("Selected"), sliderValue);
        form.add(saveButton, 1, 4);

        VBox summary = new VBox(8,
                new Label("SESSION PREVIEW"), taskSummary, durationSummary,
                readiness, status);
        summary.setPadding(new Insets(16));
        summary.setStyle("-fx-background-color: #edf4ff; -fx-background-radius: 8;");

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(24));
        root.setTop(title());
        root.setCenter(form);
        root.setRight(summary);

        updatePreview();
        Scene scene = new Scene(root, 760, 330);
        stage.setTitle("Focus Planner");
        stage.setScene(scene);
        stage.show();
    }

    private HBox title() {
        Label heading = new Label("Focus Planner");
        heading.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        Label subtitle = new Label("Build one realistic work block.");
        HBox box = new HBox(14, heading, subtitle);
        box.setAlignment(Pos.BASELINE_LEFT);
        box.setPadding(new Insets(0, 0, 22, 0));
        return box;
    }

    private void saveSession(TextField taskField, ComboBox<String> energyBox, Slider minutesSlider) {
        String task = taskField.getText().trim();
        if (task.isEmpty()) {
            status.setText("Add a task before saving.");
            readiness.setProgress(0.2);
            return;
        }
        session.configure(task, energyBox.getValue(), (int) Math.round(minutesSlider.getValue()));
        updatePreview();
        status.setText("Saved. Start with the first five minutes.");
    }

    private void updatePreview() {
        taskSummary.setText("Task: " + session.getTask());
        durationSummary.setText(session.getMinutes() + " minutes at " + session.getEnergy().toLowerCase() + " energy");
        readiness.setProgress(session.readiness());
    }

    public static void main(String[] args) {
        launch(args);
    }
}
