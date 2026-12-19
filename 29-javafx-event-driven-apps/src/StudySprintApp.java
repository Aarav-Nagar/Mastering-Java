import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Demonstrates JavaFX event handlers, lambda expressions, and UI state changes.
 */
public class StudySprintApp extends Application {
    private final Label statusLabel = new Label("Create a sprint to begin.");
    private final Label minutesLabel = new Label("25 minutes");
    private final Label progressLabel = new Label("No active sprint");
    private final ProgressBar progressBar = new ProgressBar(0);
    private StudySprint activeSprint;

    @Override
    public void start(Stage stage) {
        TextField topicField = new TextField();
        topicField.setPromptText("What will you study?");

        Slider durationSlider = new Slider(10, 60, 25);
        durationSlider.setMajorTickUnit(10);
        durationSlider.setMinorTickCount(1);
        durationSlider.setSnapToTicks(true);
        durationSlider.setShowTickLabels(true);
        durationSlider.setShowTickMarks(true);
        durationSlider.valueProperty().addListener((observable, oldValue, newValue) ->
                minutesLabel.setText(Math.round(newValue.doubleValue()) + " minutes"));

        Button createButton = new Button("Start sprint");
        Button logButton = new Button("Log 5 minutes");
        Button resetButton = new Button("Reset");
        logButton.setDisable(true);
        resetButton.setDisable(true);

        createButton.setOnAction(event -> {
            try {
                activeSprint = new StudySprint(topicField.getText(), (int) Math.round(durationSlider.getValue()));
                topicField.setDisable(true);
                durationSlider.setDisable(true);
                createButton.setDisable(true);
                logButton.setDisable(false);
                resetButton.setDisable(false);
                statusLabel.setText("Sprint started: keep the next five minutes simple.");
                refreshProgress();
            } catch (IllegalArgumentException exception) {
                statusLabel.setText(exception.getMessage());
            }
        });

        logButton.setOnAction(event -> {
            activeSprint.recordFiveMinutes();
            refreshProgress();
            if (activeSprint.isComplete()) {
                statusLabel.setText("Sprint complete. Nice focused work.");
                logButton.setDisable(true);
            } else {
                statusLabel.setText("Progress saved. Continue when you are ready.");
            }
        });

        resetButton.setOnAction(event -> {
            activeSprint = null;
            topicField.clear();
            topicField.setDisable(false);
            durationSlider.setDisable(false);
            createButton.setDisable(false);
            logButton.setDisable(true);
            resetButton.setDisable(true);
            progressBar.setProgress(0);
            progressLabel.setText("No active sprint");
            statusLabel.setText("Sprint reset. Choose a new target.");
        });

        VBox form = new VBox(10,
                new Label("Topic"), topicField,
                new Label("Duration"), durationSlider, minutesLabel,
                new HBox(10, createButton, logButton, resetButton));
        form.setPadding(new Insets(18));
        form.setMaxWidth(430);

        VBox dashboard = new VBox(12, new Label("Sprint progress"), progressLabel, progressBar, statusLabel);
        dashboard.setPadding(new Insets(18));
        dashboard.setAlignment(Pos.CENTER_LEFT);
        progressBar.setPrefWidth(390);
        statusLabel.setWrapText(true);

        BorderPane root = new BorderPane();
        Label heading = new Label("Study Sprint");
        heading.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        BorderPane.setMargin(heading, new Insets(18, 18, 0, 18));
        root.setTop(heading);
        root.setCenter(form);
        root.setBottom(dashboard);

        stage.setTitle("Study Sprint");
        stage.setScene(new Scene(root, 470, 420));
        stage.show();
    }

    private void refreshProgress() {
        progressBar.setProgress(activeSprint.progress());
        progressLabel.setText(String.format("%s: %d of %d minutes", activeSprint.getTopic(),
                activeSprint.getCompletedMinutes(), activeSprint.getPlannedMinutes()));
    }

    public static void main(String[] args) {
        launch(args);
    }
}
