import java.util.*;

public class PerformanceAnalytics {
    private PriorityQueue<StudentScore> topScores;

    public PerformanceAnalytics() {
        topScores = new PriorityQueue<>((a, b) -> b.score - a.score);
    }

    public void recordScore(String studentId, String course, int score) {
        topScores.add(new StudentScore(studentId, course, score));
    }

    public void showTopStudents() {
        System.out.println("\nTop Students:");
        int count = 0;
        for (StudentScore s : topScores) {
            if (count++ == 3)
                break;
            System.out.println(s.studentId + " - " + s.course + " - " + s.score);
        }
    }

    static class StudentScore {
        String studentId, course;
        int score;

        public StudentScore(String studentId, String course, int score) {
            this.studentId = studentId;
            this.course = course;
            this.score = score;
        }
    }
}
