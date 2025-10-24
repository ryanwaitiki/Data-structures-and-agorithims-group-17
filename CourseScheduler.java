import java.util.*;

public class CourseScheduler {
    private HashMap<String, Queue<String>> courseQueue = new HashMap<>();

    public void registerStudent(String courseCode, String studentId) {
        courseQueue.putIfAbsent(courseCode, new LinkedList<>());
        courseQueue.get(courseCode).add(studentId);
        System.out.println("Student " + studentId + " registered for " + courseCode);
    }

    public void showCourseRegistrations(String courseCode) {
        System.out.println("Students in " + courseCode + ": " + courseQueue.get(courseCode));
    }
}
