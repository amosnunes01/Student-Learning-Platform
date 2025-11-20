import java.sql.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class QuizData {

    private Connection getConnection() throws Exception {
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_learning",
                "root",
                "3Priti"
        );
    }

    public List<Question> getQuestions(int quizId) {
        List<Question> list = new ArrayList<>();

        String sql = "SELECT * FROM Quiz WHERE quiz_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, quizId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                List<String> options = Arrays.asList(
                        rs.getString("option_a"),
                        rs.getString("option_b"),
                        rs.getString("option_c"),
                        rs.getString("option_d")
                );

                list.add(new Question(
                        rs.getInt("question_id"),
                        rs.getString("question_text"),
                        options,
                        rs.getString("correct_option")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
