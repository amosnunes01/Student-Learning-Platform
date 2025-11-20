import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.List;

public class CoursePage {

    private final int studentId;
    private final CourseManager courseManager;

    public CoursePage(int studentId) {
        this.studentId = studentId;
        this.courseManager = new CourseManager();   // Now correct
    }

    public Node getView() {

        Label title = new Label("Available Courses");
        title.setFont(Font.font(22));
        title.setStyle("-fx-font-weight: bold;");

        ListView<Course> listView = new ListView<>();

        List<Course> courses = courseManager.getAllCourses();
        listView.setItems(FXCollections.observableArrayList(courses));

        // Double Click Event
        listView.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {

                Course selected = listView.getSelectionModel().getSelectedItem();

                if (selected != null) {

                    // Registration Confirm Page
                    Stage owner = (Stage) listView.getScene().getWindow();
                    CourseRegistrationPage.open(selected, studentId);


                    // Content Page
                    ContentWindow.open(selected.getName(), selected.getApi());
                }
            }
        });

        VBox root = new VBox(20, title, listView);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.TOP_CENTER);
        root.setStyle("-fx-background-color: white;");

        return root;
    }
}
