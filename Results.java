import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.VBox;
import javafx.scene.layout.StackPane;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.List;

private VBox showResult() 
{

    saveScoreToDatabase();

    VBox layout = new VBox(20);
    layout.setPadding(new Insets(20));

    Label result = new Label("Your Score: " + score + " / " + questions.size());
    result.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

    Label title = new Label("Correct Answers:");
    title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

    VBox answers = new VBox(10);

    for (Question q : questions) {
        Label qLabel = new Label(q.getQuestionText());
        qLabel.setStyle("-fx-font-weight: bold;");

        Label ans = new Label("Correct Answer: " + q.getCorrectOptionText());
        ans.setStyle("-fx-text-fill: green;");

        VBox block = new VBox(qLabel, ans);
        block.setPadding(new Insets(10));
        block.setStyle("-fx-background-color: #EAF7FF; -fx-border-color: #A0C4FF;");
        answers.getChildren().add(block);
    }

    layout.getChildren().addAll(result, title, answers);
    return layout;
}
private void saveScoreToDatabase() {
    try {
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_learning",
                "root",
                "3Priti"
        );

        PreparedStatement pst = con.prepareStatement(
                "INSERT INTO Results (User_id, Quiz_id, Score, Date_attempted) " +
                "VALUES (?, ?, ?, NOW())"
        );

        pst.setInt(1, studentId);
        pst.setInt(2, courseId);
        pst.setInt(3, score);

        pst.executeUpdate();
        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
